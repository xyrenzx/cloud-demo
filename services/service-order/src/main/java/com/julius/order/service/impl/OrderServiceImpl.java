package com.julius.order.service.impl;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

import com.julius.order.bean.Order;
import com.julius.order.service.OrderService;
import com.julius.product.bean.Product;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.cloud.client.loadbalancer.LoadBalancerClient;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

/**
 * @Description:
 * @author: renzx
 * @date :2025/9/16 10:26
 */
@Slf4j
@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    DiscoveryClient discoveryClient;
    @Autowired
    RestTemplate restTemplate;
    @Autowired
    LoadBalancerClient loadBalancerClient;

    private static final Logger log = LoggerFactory.getLogger(OrderServiceImpl.class);

    @Override
    public Order createOrder(Long productId, Long userId) {
        Product product = getProductFromLoadBalancerRemoteAnnotation(productId);
        Order order = new Order();
        order.setOrderId(1L);
        order.setTotalAmount(new BigDecimal(product.getNum()).multiply(product.getPrice()));
        order.setUserId(userId);
        order.setNickName("zhnagshan");
        order.setAddress("上海");
        order.setProductList(Arrays.asList(product));
        return order;
    }

    public Product getProductFromRemote(Long productId){
        List<ServiceInstance> instanceList =  discoveryClient.getInstances("service-product");
        ServiceInstance instance = instanceList.get(0);
        String url = "http://"+instance.getHost()+":"+instance.getPort()+"/product/"+productId;
        log.info("url ：",url);
        Product product = restTemplate.getForObject(url,Product.class);
        return product;
    }
    /** 基于负载均衡的远程调用 */
    public Product getProductFromLoadBalancerRemote(Long productId){
        ServiceInstance instance =  loadBalancerClient.choose("service-product");
        String url = "http://"+instance.getHost()+":"+instance.getPort()+"/product/"+productId;
        log.info("url ：{}",url);
        Product product = restTemplate.getForObject(url,Product.class);
        return product;
    }

    /** 基于负载均衡注解的远程调用 */
    public Product getProductFromLoadBalancerRemoteAnnotation(Long productId){
        String url = "http://service-product/product/"+productId;
        Product product = restTemplate.getForObject(url,Product.class);
        return product;
    }
}
