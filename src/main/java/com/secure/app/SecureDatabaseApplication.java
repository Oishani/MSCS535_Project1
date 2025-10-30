package com.secure.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

/**
 * Main Spring Boot Application class for Secure Database Application
 * 
 * This application demonstrates:
 * - Secure HTTPS configuration
 * - Protection against SQL injection using JPA/Hibernate
 * - Spring Security implementation
 * - Secure database access patterns
 */
@SpringBootApplication
@EnableJpaRepositories
public class SecureDatabaseApplication {

    public static void main(String[] args) {
        SpringApplication.run(SecureDatabaseApplication.class, args);
    }
}
