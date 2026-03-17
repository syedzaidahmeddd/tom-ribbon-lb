package com.loadbalance.node;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class BackendNodeApplication {

    public static void main(String[] args) {
        SpringApplication.run(BackendNodeApplication.class, args);
    }
}
