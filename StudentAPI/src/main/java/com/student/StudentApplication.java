package com.student;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * StudentApplication - Main entry point for the Student Registration API
 * This class starts the embedded Tomcat server and loads the Spring context
 */
@SpringBootApplication
public class StudentApplication {

    public static void main(String[] args) {
        SpringApplication.run(StudentApplication.class, args);
        System.out.println("===============================================");
        System.out.println("Student Registration API is running!");
        System.out.println("Access the API at: http://localhost:8081/api/students");
        System.out.println("===============================================");
    }
}
