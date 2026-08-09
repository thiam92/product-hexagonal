package com.example.product.questionnaire.application.service.reponse;

public record RepondreQuestionCommand(
        Integer idQuestion,
        Object reponse
) {}