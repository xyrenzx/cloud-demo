package com.julius.order.controller;

import com.julius.order.bean.Order;
import com.julius.order.properties.OrderProperties;
import com.julius.order.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * @Description:
 * @author: renzx
 * @date :2025/9/16 10:05
 */
//@RefreshScope
@RestController
public class OrderController {

    @Autowired
    private OrderService orderService;

    @Autowired
    OrderProperties orderProperties;


    @GetMapping("/config")
    public String getConfig(){
        return "timeout: "+orderProperties.getTimeOut() + " autoConfirm : "+ orderProperties.getAutoConfirm() + " dataBase： "+orderProperties.getDatabase();
    }

    @GetMapping("/create")
    public Order createOrder(@RequestParam("productId") Long productId,@RequestParam("userId") Long userId){
        return orderService.createOrder(productId,userId);
    }


}
