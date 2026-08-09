package com.example.product.questionnaire.domain.reponse;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Reponse {

    private Integer id;
    private final Integer idQuestion;
    private final Object valeur; // JSON brut
    private final String dateReponse;

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public Reponse(Integer idQuestion, Object valeur) {
        this.idQuestion = idQuestion;
        this.valeur = valeur;
        this.dateReponse = LocalDateTime.now().format(FORMATTER);
    }

    public Reponse(Integer id, Integer idQuestion, Object valeur) {
        this.id = id;
        this.idQuestion = idQuestion;
        this.valeur = valeur;
        this.dateReponse = LocalDateTime.now().format(FORMATTER);
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getIdQuestion() {
        return idQuestion;
    }

    public Object getValeur() {
        return valeur;
    }

    public String getDateReponse() {
        return dateReponse;
    }
}
