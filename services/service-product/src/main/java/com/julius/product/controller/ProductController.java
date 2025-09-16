package com.julius.product.controller;

import com.julius.product.bean.Product;
import com.julius.product.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

/**
 * @Description:
 * @author: renzx
 * @date :2025/9/16 10:30
 */
@RestController
public class ProductController {

    @Autowired
    private ProductService productService;
    @GetMapping("/product/{productId}")
    public Product getProduct(@PathVariable("productId") Long productId){
        System.out.println("hello");
        return productService.getProduct(productId);
    }
}
