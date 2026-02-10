package com.product;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * ProductApplication - Main entry point for the Spring Boot application
 * This class starts the embedded Tomcat server and loads the Spring context
 */
@SpringBootApplication
public class ProductApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProductApplication.class, args);
        System.out.println("===============================================");
        System.out.println("Product API is running!");
        System.out.println("Access the API at: http://localhost:8080/api/products");
        System.out.println("===============================================");
    }
}
