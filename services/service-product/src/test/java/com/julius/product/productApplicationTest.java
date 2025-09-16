package com.julius.product;

import com.alibaba.cloud.nacos.discovery.NacosServiceDiscovery;
import com.alibaba.nacos.api.exception.NacosException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;

import java.util.List;

/**
 * @Description:
 * @author: renzx
 * @date :2025/9/16 9:17
 */
@SpringBootTest
public class productApplicationTest {
    
    @Autowired
    DiscoveryClient discoveryClient;
    @Autowired
    NacosServiceDiscovery serviceDiscovery;


    @Test
    public void nacosDiscovery() throws NacosException {
        for (String service : serviceDiscovery.getServices()) {
            System.out.println(" service = " +service);
            List<ServiceInstance> serviceInstances = serviceDiscovery.getInstances(service);
            for (ServiceInstance serviceInstance : serviceInstances) {
                System.out.println("IP = "+ serviceInstance.getHost() + " port = "+ serviceInstance.getPort() );
            }
        }

    }


    @Test
    public void discovery(){
        for (String service : discoveryClient.getServices()) {
            System.out.println("service = "+service);

            List<ServiceInstance> instanceList =  discoveryClient.getInstances(service);
            for (ServiceInstance serviceInstance : instanceList) {
                System.out.println("IP = "+ serviceInstance.getHost() + " port = "+ serviceInstance.getPort() );
            }
        }
    }
}
