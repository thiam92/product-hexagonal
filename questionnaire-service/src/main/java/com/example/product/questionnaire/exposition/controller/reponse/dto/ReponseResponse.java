package com.example.product.questionnaire.exposition.controller.reponse.dto;

import com.example.product.questionnaire.domain.reponse.Reponse;

public record ReponseResponse(
        Integer id,
        Integer idQuestion,
        Object valeur,
        String dateReponse) {

    public static ReponseResponse fromDomain(Reponse reponse) {
        return new ReponseResponse(
                reponse.getId(),
                reponse.getIdQuestion(),
                reponse.getValeur(),
                reponse.getDateReponse());
    }
}