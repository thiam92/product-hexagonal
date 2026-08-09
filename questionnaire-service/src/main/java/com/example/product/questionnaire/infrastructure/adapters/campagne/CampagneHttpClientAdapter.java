package com.example.product.questionnaire.infrastructure.adapters.campagne;

import com.example.product.questionnaire.domain.port.CampagneRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

@Component
public class CampagneHttpClientAdapter implements CampagneRepository {

    private final WebClient webClient;

    public CampagneHttpClientAdapter(
            @Value("${services.campagne.base-url}") String campagneBaseUrl) {
        this.webClient = WebClient.builder()
                .baseUrl(campagneBaseUrl)
                .build();
    }

    @Override
    public boolean existsById(Integer id) {
        try {
            webClient.get()
                    .uri("/api/campagnes/search/{id}", id)
                    .retrieve()
                    .toBodilessEntity()
                    .block();
            return true;
        } catch (WebClientResponseException e) {
            if (e.getStatusCode() == HttpStatus.NOT_FOUND) {
                return false;
            }
            throw e;
        }
    }
}
