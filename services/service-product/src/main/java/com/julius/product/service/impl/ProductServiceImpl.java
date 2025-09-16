package com.julius.product.service.impl;
import java.math.BigDecimal;

import com.julius.product.bean.Product;
import com.julius.product.service.ProductService;
import org.springframework.stereotype.Service;

/**
 * @Description:
 * @author: renzx
 * @date :2025/9/16 10:32
 */
@Service
public class ProductServiceImpl implements ProductService {
    @Override
    public Product getProduct(Long productId) {
        Product product = new Product();
        product.setProductId(productId);
        product.setPrice(new BigDecimal("10"));
        product.setProductName("苹果"+productId);
        product.setNum(2);
        return product;
    }
}
