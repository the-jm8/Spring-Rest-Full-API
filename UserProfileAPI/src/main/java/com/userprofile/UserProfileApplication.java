package com.userprofile;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * UserProfileApplication - Main entry point for the Spring Boot application
 * This class starts the embedded Tomcat server and loads the Spring context
 */
@SpringBootApplication
public class UserProfileApplication {

    public static void main(String[] args) {
        SpringApplication.run(UserProfileApplication.class, args);
        System.out.println("===============================================");
        System.out.println("User Profile Management API is running!");
        System.out.println("Access the API at: http://localhost:8080/api/users");
        System.out.println("===============================================");
    }
}
