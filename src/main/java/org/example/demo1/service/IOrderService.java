package org.example.demo1.service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.example.demo1.dto.OrderDTO;
import org.example.demo1.dto.Result;
import org.example.demo1.po.Order;

/**
 * 订单服务类
 * @author DIE-4Y
 * @date 2026/6/10
 **/
public interface IOrderService extends IService<Order> {
    Result order(OrderDTO orderDTO);

    Result pay(Long orderId);
}
