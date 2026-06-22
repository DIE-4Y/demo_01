package org.example.demo1.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.lang.Snowflake;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.spring.core.RocketMQTemplate;
import org.example.demo1.dto.OrderDTO;
import org.example.demo1.dto.Result;
import org.example.demo1.dto.UserDTO;
import org.example.demo1.mapper.OrderMapper;
import org.example.demo1.po.Order;
import org.example.demo1.service.IOrderService;
import org.example.demo1.service.IProductService;
import org.example.demo1.utils.OrderConstants;
import org.example.demo1.utils.RedisConstants;
import org.example.demo1.utils.RocketMQConstants;
import org.example.demo1.utils.UserHolder;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * @Author: DIE-4Y
 * @CreateTime: 2026-06-10
 * @Description: 订单实现类
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class OrderServiceImpl extends ServiceImpl<OrderMapper, Order> implements IOrderService {
    private final OrderMapper orderMapper;
    private final RedissonClient redissonClient;
    private final IProductService productService;
    private final Snowflake snowflake;
    private final RocketMQTemplate rocketMQTemplate;

    /**
     * 下单
     * @param orderDTO
     * @return org.example.demo1.dto.Result
     * @author DIE-4Y
     * @date 2026/6/14
     **/
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Result order(OrderDTO orderDTO) {
        Order order = BeanUtil.toBean(orderDTO, Order.class);
        UserDTO user = UserHolder.get();
        Long userId = user.getId();
        order.setUserId(userId)
                .setTotalPrice(orderDTO.getPrice().multiply(new BigDecimal(order.getQuantity())));
        // 防止集群重复下单
        RLock lock = redissonClient.getLock(RedisConstants.ORDER_LOCKED + userId);
        try {
            boolean success = lock.tryLock();
            if (!success) {
                log.error("获取锁失败");
                return Result.fail("请勿重复下单");
            }

            LambdaQueryWrapper<Order> wrapper = new LambdaQueryWrapper<>();
            wrapper.eq(Order::getUserId, userId)
                    .eq(Order::getStatus, OrderConstants.UNPAYED);
            if (count(wrapper) > 0) {
                return Result.fail("还有订单未支付，请支付后再下单");
            }

            // 采用乐观锁判断是否能下单
            Integer stock = productService.getById(order.getProductId()).getStock();
            if (stock < order.getQuantity()) {
                return Result.fail("库存不足");
            }

            // 雪花算法给出orderId
            order.setId(snowflake.nextId())
                    .setStatus(OrderConstants.UNPAYED);

            // 创建订单,等待支付
            boolean b = productService.update()
                    .eq("id", order.getProductId())
                    .setSql("stock = stock - " + order.getQuantity())
                    .gt("stock", order.getQuantity())
                    .update();
            if (!b) {
                return Result.fail("库存不足");
            }

            orderMapper.createOrder(order);

            // 采用RocketMQ的延迟队列实现订单支付超时取消
            Message<String> message = MessageBuilder.withPayload(order.getId().toString()).build();
            rocketMQTemplate.syncSend(RocketMQConstants.MESSAGE_CANCELED_TOPIC, message, 3000, 18);

        } catch (Exception e) {
            throw new RuntimeException(e);
        } finally {
            if (lock.isHeldByCurrentThread()) {
                lock.unlock();
            }
        }

        return Result.ok();
    }

    @Override
    public Result pay(Long orderId) {
        RLock lock = redissonClient.getLock(OrderConstants.ORDER_CANCELED_LOCKED + orderId);
        try {
            boolean b = lock.tryLock();
            if (!b) {
                // 获取锁失败
                return Result.fail("请勿重复支付");
            }

            Order order = getById(orderId);
            order.setUpdateTime(LocalDateTime.now())
                    .setStatus(OrderConstants.PAYED);
            updateById(order);
            return Result.ok();
        } catch (Exception e) {
            throw new RuntimeException(e);
        } finally {
            lock.unlock();
        }
    }
}
