package com.example.product.questionnaire.exposition.controller.reponse.dto;

import java.util.List;

public record QuestionAvecReponsesResponse(
        Integer idQuestion,
        String libelle,
        String typeQuestion,
        Object propositions,
        Object lignes,
        Object colonnes,
        Boolean obligatoire,
        Integer ordre,
        List<ReponseItemResponse> reponses) {

    public static QuestionAvecReponsesResponse fromApplication(
            com.example.product.questionnaire.application.service.reponse.QuestionAvecReponsesResponse response) {
        return new QuestionAvecReponsesResponse(
                response.idQuestion(),
                response.libelle(),
                response.typeQuestion(),
                response.propositions(),
                response.lignes(),
                response.colonnes(),
                response.obligatoire(),
                response.ordre(),
                response.reponses().stream()
                        .map(ReponseItemResponse::fromApplication)
                        .toList());
    }

    public record ReponseItemResponse(
            Integer idReponse,
            Object valeur,
            String dateReponse) {
        public static ReponseItemResponse fromApplication(
                com.example.product.questionnaire.application.service.reponse.ReponseItem response) {
            return new ReponseItemResponse(
                    response.idReponse(),
                    response.valeur(),
                    response.dateReponse());
        }
    }
}