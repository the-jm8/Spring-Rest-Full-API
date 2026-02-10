package com.library;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * LibraryApplication - Main entry point for the Spring Boot application
 * This class starts the embedded Tomcat server and loads the Spring context
 */
@SpringBootApplication
public class LibraryApplication {

    public static void main(String[] args) {
        SpringApplication.run(LibraryApplication.class, args);
        System.out.println("===============================================");
        System.out.println("Library API is running!");
        System.out.println("Access the API at: http://localhost:8080/api/books");
        System.out.println("===============================================");
    }
}
