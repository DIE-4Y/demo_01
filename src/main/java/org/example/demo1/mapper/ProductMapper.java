package org.example.demo1.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.example.demo1.annotation.AutoTime;
import org.example.demo1.enumeration.OperationType;
import org.example.demo1.po.Product;

/**
 * 产品接口
 * @author DIE-4Y
 * @date 2026/6/10
 **/
@Mapper
public interface ProductMapper extends BaseMapper<Product> {

    @AutoTime(OperationType.Create)
    Long add(Product product);
}
