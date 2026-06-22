package org.example.demo1.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.example.demo1.annotation.AutoTime;
import org.example.demo1.enumeration.OperationType;
import org.example.demo1.po.Order;

/**
 * 订单接口
 * @author DIE-4Y
 * @date 2026/6/10
 **/
@Mapper
public interface OrderMapper extends BaseMapper<Order> {

    /**
     * 创建订单
     * @param order
     * @return void
     * @author DIE-4Y
     * @date 2026/6/14
     **/
    @AutoTime(OperationType.Create)
    @Insert("insert into `order`(id, user_id, product_id, quantity, total_price, create_time, update_time)" +
            " VALUES (#{id}, #{userId}, #{productId}, #{quantity}, #{totalPrice}, #{createTime}, #{updateTime})")
    void createOrder(Order order);
}
