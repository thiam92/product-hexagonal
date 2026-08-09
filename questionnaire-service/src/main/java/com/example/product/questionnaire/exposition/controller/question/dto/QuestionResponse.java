package com.example.product.questionnaire.exposition.controller.question.dto;

import com.example.product.questionnaire.domain.question.ConditionQuestion;
import com.example.product.questionnaire.domain.question.Question;

import java.util.List;

public record QuestionResponse(
        Integer id,
        String libelle,
        String type,
        List<String> propositions,
        List<String> lignes,
        List<String> colonnes,
        Integer ordre,
        boolean obligatoire,
        Integer idCampagne,
        ConditionResponse condition) {

    public static QuestionResponse fromDomain(Question question) {
        return new QuestionResponse(
                question.getId(),
                question.getLibelle(),
                question.getType().name(),
                question.getPropositions(),
                question.getLignes(),
                question.getColonnes(),
                question.getOrdre(),
                question.isObligatoire(),
                question.getIdCampagne(),
                question.getCondition() != null ? ConditionResponse.fromDomain(question.getCondition()) : null);
    }

    public record ConditionResponse(
            Integer questionSourceId,
            String ligne,
            String valeurAttendue) {
        public static ConditionResponse fromDomain(ConditionQuestion conditionQuestion) {
            return new ConditionResponse(
                    conditionQuestion.getQuestionSourceId(),
                    conditionQuestion.getLigne(),
                    conditionQuestion.getValeurAttendue());
        }
    }
}