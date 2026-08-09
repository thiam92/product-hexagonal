package com.example.product.questionnaire.exposition.controller.question.dto;

import com.example.product.questionnaire.application.service.question.CreateQuestionCommand;
import com.example.product.questionnaire.domain.question.TypeQuestion;

import java.util.List;

public record CreateQuestionRequest(
        String libelle,
        TypeQuestion type,
        List<String> propositions,
        List<String> lignes,
        List<String> colonnes,
        Integer ordre,
        boolean obligatoire,
        ConditionRequest condition
) {

    public CreateQuestionCommand toCommand() {
        return new CreateQuestionCommand(
                libelle,
                type,
                propositions,
                lignes,
                colonnes,
                ordre,
                obligatoire,
                condition != null ? condition.toCommand() : null
        );
    }

    public record ConditionRequest(
            Integer questionSourceOrdre,
            String ligne,
            String valeurAttendue
    ) {
        public CreateQuestionCommand.ConditionCommand toCommand() {
            return new CreateQuestionCommand.ConditionCommand(
                    questionSourceOrdre,
                    ligne,
                    valeurAttendue
            );
        }
    }
}