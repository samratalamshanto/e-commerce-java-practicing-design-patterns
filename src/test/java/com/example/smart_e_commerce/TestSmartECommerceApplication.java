package com.example.smart_e_commerce;

import org.springframework.boot.SpringApplication;

public class TestSmartECommerceApplication {

	public static void main(String[] args) {
		SpringApplication.from(SmartECommerceApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
