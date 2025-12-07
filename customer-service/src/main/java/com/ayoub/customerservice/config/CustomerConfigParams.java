package com.ayoub.customerservice.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * @author ayoub
 **/
@ConfigurationProperties(prefix = "customer.params")
public record CustomerConfigParams(int x, int y) {
}
