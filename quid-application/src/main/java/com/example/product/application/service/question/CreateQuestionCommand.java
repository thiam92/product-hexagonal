package com.example.product.application.service.question;

import com.example.product.domain.question.TypeQuestion;

import java.util.List;

public record CreateQuestionCommand(
        String libelle,
        TypeQuestion type,
        List<String> propositions,
        List<String> lignes,
        List<String> colonnes,
        Integer ordre,
        ConditionCommand condition
) {
    public record ConditionCommand(
            Integer questionSourceOrdre,
            String ligne,
            String valeurAttendue
    ) {}
}