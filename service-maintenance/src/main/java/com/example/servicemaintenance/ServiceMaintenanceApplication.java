package com.example.servicemaintenance;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class ServiceMaintenanceApplication {

	public static void main(String[] args) {
		SpringApplication.run(ServiceMaintenanceApplication.class, args);
	}

}
