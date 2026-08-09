package com.example.product.questionnaire.application.service.reponse;

public record ReponseItem(
        Integer idReponse,
        Object valeur,
        String dateReponse
) {}