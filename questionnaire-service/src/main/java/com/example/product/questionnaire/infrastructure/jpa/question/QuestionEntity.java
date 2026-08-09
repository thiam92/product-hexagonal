package com.example.product.questionnaire.infrastructure.jpa.question;


import jakarta.persistence.*;

@Entity
@Table(name = "QUESTION")
public class QuestionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_question")
    private Integer id;

    private String libelle;

    @Column(name = "type_question")
    private String typeQuestion;

    private Integer ordre;

    private boolean obligatoire;

    @Column(name = "id_campagne")
    private Integer idCampagne;

    // Stocké en JSON dans la base
    @Column(columnDefinition = "json")
    private String propositions;

    @Column(columnDefinition = "json")
    private String lignes;

    @Column(columnDefinition = "json")
    private String colonnes;
    @Column(name = "condition_question_id")
    private Integer conditionQuestionId;

    @Column(name = "condition_valeur")
    private String conditionValeur;

    @Column(name = "condition_ligne")
    private String conditionLigne;
    // ------------------------------------------------------------
    // Getters & Setters
    // ------------------------------------------------------------

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public String getTypeQuestion() {
        return typeQuestion;
    }

    public void setTypeQuestion(String typeQuestion) {
        this.typeQuestion = typeQuestion;
    }

    public Integer getOrdre() {
        return ordre;
    }

    public void setOrdre(Integer ordre) {
        this.ordre = ordre;
    }

    public boolean isObligatoire() {
        return obligatoire;
    }

    public void setObligatoire(boolean obligatoire) {
        this.obligatoire = obligatoire;
    }

    public Integer getIdCampagne() {
        return idCampagne;
    }

    public void setIdCampagne(Integer idCampagne) {
        this.idCampagne = idCampagne;
    }

    public String getPropositions() {
        return propositions;
    }

    public void setPropositions(String propositions) {
        this.propositions = propositions;
    }

    public Integer getConditionQuestionId() {
        return conditionQuestionId;
    }

    public void setConditionQuestionId(Integer conditionQuestionId) {
        this.conditionQuestionId = conditionQuestionId;
    }

    public String getConditionValeur() {
        return conditionValeur;
    }

    public void setConditionValeur(String conditionValeur) {
        this.conditionValeur = conditionValeur;
    }

    public String getLignes() {
        return lignes;
    }

    public void setLignes(String lignes) {
        this.lignes = lignes;
    }

    public String getColonnes() {
        return colonnes;
    }

    public void setColonnes(String colonnes) {
        this.colonnes = colonnes;
    }

    public String getConditionLigne() {
        return conditionLigne;
    }

    public void setConditionLigne(String conditionLigne) {
        this.conditionLigne = conditionLigne;
    }
}
