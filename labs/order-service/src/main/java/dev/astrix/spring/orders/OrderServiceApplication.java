package dev.astrix.spring.orders;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Starts the Spring Learning Order Service application.
 */
@SpringBootApplication
public class OrderServiceApplication {

    /**
     * Boots the application using Spring Boot's auto-configured runtime.
     *
     * @param args command-line arguments passed to the application
     */
    public static void main(String[] args) {
        SpringApplication.run(OrderServiceApplication.class, args);
    }
}
