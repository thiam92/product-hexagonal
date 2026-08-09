package com.example.product.questionnaire.domain.question;

public class ConditionQuestion {

    private final Integer questionSourceId;
    private final String ligne;
    private final String valeurAttendue;

    public ConditionQuestion(Integer questionSourceId,String ligne, String valeurAttendue) {
        this.questionSourceId = questionSourceId;
        this.ligne = ligne;
        this.valeurAttendue = valeurAttendue;
    }

    public Integer getQuestionSourceId() {
        return questionSourceId;
    }

    public String getValeurAttendue() {
        return valeurAttendue;
    }

    public String getLigne() {
        return ligne;
    }
}
