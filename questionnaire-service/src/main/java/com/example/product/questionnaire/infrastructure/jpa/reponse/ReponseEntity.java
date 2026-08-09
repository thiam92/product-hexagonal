package com.example.product.questionnaire.infrastructure.jpa.reponse;

import jakarta.persistence.*;

@Entity
@Table(name = "reponse")
public class ReponseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_reponse")
    private Integer id;

    @Column(name = "id_question", nullable = false)
    private Integer idQuestion;

    @Column(columnDefinition = "json")
    private String valeur;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getIdQuestion() {
        return idQuestion;
    }

    public void setIdQuestion(Integer idQuestion) {
        this.idQuestion = idQuestion;
    }

    public String getValeur() {
        return valeur;
    }

    public void setValeur(String valeur) {
        this.valeur = valeur;
    }
}
