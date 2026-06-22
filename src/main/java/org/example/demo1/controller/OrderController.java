package org.example.demo1.controller;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.demo1.dto.OrderDTO;
import org.example.demo1.dto.Result;
import org.example.demo1.service.IOrderService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * @Author: DIE-4Y
 * @CreateTime: 2026-06-10
 * @Description: 订单控制器
 */
@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/order")
public class OrderController {
    private final IOrderService orderService;

    /**
     * 下单
     * @param orderDTO
     * @return org.example.demo1.dto.Result
     * @author DIE-4Y
     * @date 2026/6/14
     **/
    @PostMapping("/place")
    public Result order(@RequestBody OrderDTO orderDTO) {
        return orderService.order(orderDTO);
    }


    /**
     * 支付
     * @param orderId
     * @return org.example.demo1.dto.Result
     * @author DIE-4Y
     * @date 2026/6/17
     **/
    @PostMapping("/pay")
    public Result pay(@RequestParam("orderId") Long orderId) {
        return orderService.pay(orderId);
    }
}

