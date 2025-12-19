package com.muneesh;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication

@ComponentScan(basePackages = {"com.muneesh"})
public class IrctcDemoApplication {

	public static void main(String[] args) {
		System.out.println("welcome to Springboot IRCTC demo application");
		SpringApplication.run(IrctcDemoApplication.class, args);
	}
 }
