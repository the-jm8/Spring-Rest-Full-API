package com.restaurant;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * RestaurantApplication - Main entry point for the Restaurant Menu Management API
 * This class starts the embedded Tomcat server and loads the Spring context
 */
@SpringBootApplication
public class RestaurantApplication {

    public static void main(String[] args) {
        SpringApplication.run(RestaurantApplication.class, args);
        System.out.println("===============================================");
        System.out.println("Restaurant Menu Management API is running!");
        System.out.println("Access the API at: http://localhost:8082/api/menu");
        System.out.println("===============================================");
    }
}
