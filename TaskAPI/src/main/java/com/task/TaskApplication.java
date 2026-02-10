package com.task;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * TaskApplication - Main entry point for the Spring Boot application
 * This class starts the embedded Tomcat server and loads the Spring context
 */
@SpringBootApplication
public class TaskApplication {

    public static void main(String[] args) {
        SpringApplication.run(TaskApplication.class, args);
        System.out.println("===============================================");
        System.out.println("Task Management API is running!");
        System.out.println("Access the API at: http://localhost:8080/api/tasks");
        System.out.println("===============================================");
    }
}
