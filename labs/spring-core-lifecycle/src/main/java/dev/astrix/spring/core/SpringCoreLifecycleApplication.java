package dev.astrix.spring.core;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Boots the Spring Core lifecycle learning application.
 */
@SpringBootApplication
public class SpringCoreLifecycleApplication {

    /**
     * Starts the application context and its managed components.
     *
     * @param args command-line arguments passed to Spring Boot
     */
    public static void main(String[] args) {
        SpringApplication.run(SpringCoreLifecycleApplication.class, args);
    }
}
