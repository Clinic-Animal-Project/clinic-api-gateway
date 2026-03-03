package com.clinicanimal.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class ClinicApiGatewayApplication {

    public static void main(String[] args) {
        SpringApplication.run(ClinicApiGatewayApplication.class, args);
    }

}
