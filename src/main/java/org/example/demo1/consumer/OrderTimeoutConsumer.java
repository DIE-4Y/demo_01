package org.example.demo1.consumer;


import lombok.RequiredArgsConstructor;
import org.apache.rocketmq.spring.annotation.RocketMQMessageListener;
import org.apache.rocketmq.spring.core.RocketMQListener;
import org.example.demo1.po.Order;
import org.example.demo1.service.IOrderService;
import org.example.demo1.service.IProductService;
import org.example.demo1.utils.OrderConstants;
import org.example.demo1.utils.RocketMQConstants;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

/**
 * @Author: DIE-4Y
 * @CreateTime: 2026-06-16
 * @Description: 超时订单消费者
 */
@Component
@RequiredArgsConstructor
@RocketMQMessageListener(topic = RocketMQConstants.MESSAGE_CANCELED_TOPIC, consumerGroup = RocketMQConstants.MESSAGE_CANCELED_GROUP)
public class OrderTimeoutConsumer implements RocketMQListener<String> {
    private final IOrderService orderService;
    private final RedissonClient redissonClient;
    private final IProductService productService;

    @Override
    public void onMessage(String orderStrId) {
        Long orderId = Long.valueOf(orderStrId);

        Order order = orderService.getById(orderId);
        // 订单不存在或者已经支付
        if (order == null || order.getStatus() != OrderConstants.UNPAYED) {
            return;
        }

        // 防止与支付同时处理订单
        RLock lock = redissonClient.getLock(OrderConstants.ORDER_CANCELED_LOCKED + orderId);
        try {
            boolean b = lock.tryLock();
            if (!b) {
                // 获取锁失败说明正在支付
                return;
            }

            // 归还库存
            productService.update()
                    .eq("id", order.getProductId())
                    .setSql("stock = stock + " + order.getQuantity())
                    .update();

            order.setStatus(OrderConstants.CANCELED)
                    .setUpdateTime(LocalDateTime.now());
            orderService.updateById(order);

        } catch (Exception e) {
            throw new RuntimeException(e);
        } finally {
            if (lock.isHeldByCurrentThread()) {
                lock.unlock();
            }
        }
    }
}
