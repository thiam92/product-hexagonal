package com.example.product.questionnaire.infrastructure.jpa.question;


import com.example.product.questionnaire.domain.question.ConditionQuestion;
import com.example.product.questionnaire.domain.question.Question;
import com.example.product.questionnaire.domain.question.TypeQuestion;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class QuestionMapper {

    private final ObjectMapper objectMapper = new ObjectMapper();

    // ------------------------------------------------------------
    // 👉 Domain → Entity
    // ------------------------------------------------------------
    public QuestionEntity toEntity(Question domain) {
        QuestionEntity entity = new QuestionEntity();

        entity.setId(domain.getId());
        entity.setLibelle(domain.getLibelle());
        entity.setTypeQuestion(domain.getType().name());
        entity.setOrdre(domain.getOrdre());
        entity.setObligatoire(domain.isObligatoire());
        entity.setIdCampagne(domain.getIdCampagne());
        // Propositions JSON
        try {
            entity.setPropositions(objectMapper.writeValueAsString(domain.getPropositions()));
            entity.setLignes(objectMapper.writeValueAsString(domain.getLignes()));
            entity.setColonnes(objectMapper.writeValueAsString(domain.getColonnes()));
        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }

        // Condition
        if (domain.getCondition() != null) {
            entity.setConditionQuestionId(domain.getCondition().getQuestionSourceId());
            entity.setConditionValeur(domain.getCondition().getValeurAttendue());
            entity.setConditionLigne(domain.getCondition().getLigne());
        }

        return entity;
    }

    // ------------------------------------------------------------
    // 👉 Entity → Domain
    // ------------------------------------------------------------
    public Question toDomain(QuestionEntity entity) {
        try {
            List<String> propositions = readJsonOrNull(entity.getPropositions(), new TypeReference<>() {});
            List<String> lignes = readJsonOrNull(entity.getLignes(), new TypeReference<>() {});
            List<String> colonnes = readJsonOrNull(entity.getColonnes(), new TypeReference<>() {});

            ConditionQuestion condition = null;
            if (entity.getConditionQuestionId() != null) {
                condition = new ConditionQuestion(
                        entity.getConditionQuestionId(),
                        entity.getConditionLigne(),
                        entity.getConditionValeur()
                );
            }

            return new Question(
                    entity.getId(),
                    entity.getLibelle(),
                    TypeQuestion.valueOf(entity.getTypeQuestion()),
                    propositions,
                    lignes,
                    colonnes,
                    entity.getOrdre(),
                    entity.isObligatoire(),
                    condition,
                    entity.getIdCampagne()
            );

        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }
    }

    private <T> T readJsonOrNull(String json, TypeReference<T> type) {
        if (json == null) return null;
        try {
            return objectMapper.readValue(json, type);
        } catch (Exception e) {
            throw new RuntimeException("Erreur de parsing JSON : " + json, e);
        }
    }

}