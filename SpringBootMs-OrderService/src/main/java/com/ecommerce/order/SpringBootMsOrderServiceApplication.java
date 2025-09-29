package com.ecommerce.order;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients(basePackages = "com.ecommerce.order.client")
@EnableDiscoveryClient
public class SpringBootMsOrderServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringBootMsOrderServiceApplication.class, args);
	}

}
