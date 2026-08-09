package com.example.product.campagne.exposition.controller.campagne.dto;



import com.example.product.campagne.domain.Campagne;

import java.time.LocalDateTime;
import java.util.UUID;

public record CampagneResponse(
        Integer id,
        String titre,
        String description,
        LocalDateTime dateCreation,
        LocalDateTime dateExpiration,
        String statut
) {

    public static CampagneResponse fromDomain(Campagne campagne) {
        return new CampagneResponse(
                campagne.getId(),
                campagne.getTitre(),
                campagne.getDescription(),
                campagne.getDateCreation(),
                campagne.getDateExpiration(),
                campagne.getStatut().name()
        );
    }
}