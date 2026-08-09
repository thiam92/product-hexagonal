package com.example.product.questionnaire.application.service.reponse;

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
        List<ReponseItem> reponses
) {}

