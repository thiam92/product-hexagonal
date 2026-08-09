package com.example.product.questionnaire.application.service.question;

import com.example.product.questionnaire.domain.question.TypeQuestion;

import java.util.List;

public record CreateQuestionCommand(
        String libelle,
        TypeQuestion type,
        List<String> propositions,
        List<String> lignes,
        List<String> colonnes,
        Integer ordre,
        Boolean obligatoire,
        ConditionCommand condition
) {
    public record ConditionCommand(
            Integer questionSourceOrdre,
            String ligne,
            String valeurAttendue
    ) {}
}