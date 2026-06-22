package org.example.demo1.service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.example.demo1.dto.Result;
import org.example.demo1.po.Product;

/**
 * 产品服务类
 * @author DIE-4Y
 * @date 2026/6/10
 **/
public interface IProductService extends IService<Product> {
    Result add(Product product);
}
