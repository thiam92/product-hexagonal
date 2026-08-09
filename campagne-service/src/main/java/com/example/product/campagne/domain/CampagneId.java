package com.example.product.campagne.domain;

import java.util.UUID;

public record CampagneId(String value) {
    public CampagneId {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("L'id de campagne ne peut pas être vide");
        }
    }

    public static CampagneId newId() {
        return new CampagneId(UUID.randomUUID().toString());
    }
}
