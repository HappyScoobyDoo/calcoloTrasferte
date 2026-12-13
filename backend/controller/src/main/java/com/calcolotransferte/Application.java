package com.calcolotransferte;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Classe principale dell'applicazione Spring Boot.
 */
@SpringBootApplication(scanBasePackages = "com.calcolotransferte")
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}