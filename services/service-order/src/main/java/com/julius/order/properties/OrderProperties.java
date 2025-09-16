package com.julius.order.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * @Description:
 * @author: renzx
 * @date :2025/9/16 14:31
 */
@Component
@ConfigurationProperties(prefix = "order")
@Data
public class OrderProperties {
    String TimeOut;
    String autoConfirm;
    String database;
}
