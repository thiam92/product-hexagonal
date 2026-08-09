package com.example.product.questionnaire.domain.question;

public enum TypeQuestion {
    LIBRE,
    CHOIX_SIMPLE,
    CHOIX_MULTIPLE,
    MATRICE_RADIO,
    MATRICE_CHECKBOX;
    public boolean estAvecPropositions() {
        return this == CHOIX_SIMPLE || this == CHOIX_MULTIPLE;
    }
}
