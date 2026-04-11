package com.example.product.exposition.controller.campagne.dto;

import java.time.LocalDateTime;

public record CreateCampagneRequest(
        String titre,
        String description,
        LocalDateTime dateExpiration
) {}