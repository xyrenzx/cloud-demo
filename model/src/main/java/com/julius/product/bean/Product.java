package com.julius.product.bean;



import java.math.BigDecimal;

/**
 * @Description:
 * @author: renzx
 * @date :2025/9/16 10:07
 */

public class Product {
    private Long productId;
    private BigDecimal price;
    private String productName;
    private int num;

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public int getNum() {
        return num;
    }

    public void setNum(int num) {
        this.num = num;
    }
}
