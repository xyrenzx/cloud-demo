package com.julius.order.service;

import com.julius.order.bean.Order;

public interface OrderService {

   public Order createOrder(Long productId, Long userId);
}
