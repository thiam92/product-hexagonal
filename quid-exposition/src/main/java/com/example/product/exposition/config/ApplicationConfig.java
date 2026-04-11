package com.example.product.exposition.config;

import com.example.product.application.service.ProductService;
import com.example.product.application.service.campagne.CampagneService;
import com.example.product.domain.port.CampagneRepository;
import com.example.product.domain.port.ProductRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ApplicationConfig {

    @Bean
    public ProductService productService(ProductRepository repository) {
        return new ProductService(repository);
    }

    @Bean
    public CampagneService campagneService(CampagneRepository repository) {
        return new CampagneService(repository);
    }
}
