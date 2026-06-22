package org.example.demo1.controller;


import lombok.extern.slf4j.Slf4j;
import org.example.demo1.dto.Result;
import org.example.demo1.po.Product;
import org.example.demo1.service.IProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @Author: DIE-4Y
 * @CreateTime: 2026-06-10
 * @Description: 产品控制器
 */

@Slf4j
@RestController
@RequestMapping("/product")
public class ProductController {
    @Autowired
    private IProductService productService;

    @PostMapping("/add")
    public Result add(@RequestBody Product product) {
        return productService.add(product);
    }
}
