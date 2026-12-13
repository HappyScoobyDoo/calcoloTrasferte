package com.calcolotransferte.configurations;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

/**
 * Classe principale dell'applicazione Spring Boot.
 */
@SpringBootApplication(scanBasePackages = "com.calcolotransferte")
@EntityScan(basePackages = "com.calcolotransferte.entity")
@EnableJpaRepositories(basePackages = "com.calcolotransferte.repository")
public class CalcoloTransferteApplication {

    public static void main(String[] args) {
        SpringApplication.run(CalcoloTransferteApplication.class, args);
    }
}