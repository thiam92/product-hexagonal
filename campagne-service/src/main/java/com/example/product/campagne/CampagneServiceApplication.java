package com.example.product.campagne;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EntityScan("com.example.product.campagne")
@EnableJpaRepositories("com.example.product.campagne")
public class CampagneServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(CampagneServiceApplication.class, args);
    }
}
