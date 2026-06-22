package org.example.demo1.service.impl;


import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.example.demo1.dto.Result;
import org.example.demo1.mapper.ProductMapper;
import org.example.demo1.po.Product;
import org.example.demo1.service.IProductService;
import org.example.demo1.utils.RedisConstants;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

/**
 * @Author: DIE-4Y
 * @CreateTime: 2026-06-10
 * @Description: 订单实现类
 */

@Service
@RequiredArgsConstructor
public class ProductServiceImpl extends ServiceImpl<ProductMapper, Product> implements IProductService {
    private final ProductMapper productMapper;
    private final StringRedisTemplate redisTemplate;

    /**
     * 添加商品
     * @author DIE-4Y
     * @date 2026/6/14
     **/
    @Override
    public Result add(Product product) {
        Long productId = productMapper.add(product);
        // 存入商品数量到Redis
        redisTemplate.opsForValue().set(RedisConstants.PRODUCT_STOCK_NUM + productId, product.getStock().toString());
        return null;
    }
}
