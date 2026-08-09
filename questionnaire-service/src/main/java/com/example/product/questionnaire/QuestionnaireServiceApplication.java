package com.example.product.questionnaire;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EntityScan("com.example.product.questionnaire")
@EnableJpaRepositories("com.example.product.questionnaire")
public class QuestionnaireServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(QuestionnaireServiceApplication.class, args);
    }
}
