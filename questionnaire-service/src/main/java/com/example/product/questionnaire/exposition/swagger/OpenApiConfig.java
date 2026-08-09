package com.example.product.questionnaire.exposition.swagger;

import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;
import io.swagger.v3.oas.models.OpenAPI;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI apiInfo() {
        return new OpenAPI()
                .info(new Info()
                        .title("Questionnaire Operation Swagger")
                        .description("API Questions & Réponses")
                        .version("1.0.0"))
                .servers(List.of(new Server().url("http://localhost:8080").description("Gateway")));
    }

}
