package com.jobplatform1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
//@EnableDiscoveryClient
//@EnableEurekaServer
////@ComponentScan(basePackages = "com.jobplatform1.Entity")
//@EntityScan(basePackages = "com.jobplatform1.Entity")
//@EnableJpaRepositories(basePackages = "com.jobplatform1.Repository")
//@ComponentScan(basePackages ="com.jobplatform1")
public class JobPlatform1Application {

	public static void main(String[] args) {
		SpringApplication.run(JobPlatform1Application.class, args);
	}

}
