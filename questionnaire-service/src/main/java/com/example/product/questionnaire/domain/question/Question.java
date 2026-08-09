package com.example.product.questionnaire.domain.question;

import java.util.List;
import java.util.Objects;

public class Question {

    private Integer id;
    private final String libelle;
    private final TypeQuestion type;
    private final List<String> propositions;
    private final List<String> lignes;
    private final List<String> colonnes;
    private final Integer ordre;
    private ConditionQuestion condition;

    private final Integer idCampagne;

    private  boolean obligatoire;

    // ------------------------------------------------------------
    // 👉 Constructeur métier (création d'une nouvelle question)
    // ------------------------------------------------------------
    public Question(String libelle,
                    TypeQuestion type,
                    List<String> propositions,
                    List<String> lignes,
                    List<String> colonnes,
                    Integer ordre,
                    boolean obligatoire,
                    ConditionQuestion condition,Integer idCampagne) {

        this.libelle = Objects.requireNonNull(libelle, "Le libellé est obligatoire");
        this.type = Objects.requireNonNull(type, "Le type de question est obligatoire");
        this.ordre = Objects.requireNonNull(ordre, "L'ordre est obligatoire");
        this.obligatoire=obligatoire;
        this.condition = condition;

        // Validation métier
        if (type.estAvecPropositions() && (propositions == null || propositions.isEmpty())) {
            throw new IllegalArgumentException("Les questions à choix doivent avoir des propositions");
        }

        if (!type.estAvecPropositions() && propositions != null && !propositions.isEmpty()) {
            throw new IllegalArgumentException("Les questions libres ne doivent pas avoir de propositions");
        }

        this.propositions = propositions;
        this.lignes = lignes;
        this.colonnes = colonnes;
        this.idCampagne = idCampagne;

    }

    // ------------------------------------------------------------
    // 👉 Constructeur interne (reconstruction depuis la base)
    // ------------------------------------------------------------
    public Question(Integer id,
                    String libelle,
                    TypeQuestion type,
                    List<String> propositions,
                    List<String> lignes,
                    List<String> colonnes,
                    Integer ordre,
                    boolean obligatoire,
                    ConditionQuestion condition, Integer idCampagne) {

        this.id = id;
        this.libelle = libelle;
        this.type = type;
        this.propositions = propositions;
        this.lignes = lignes;
        this.colonnes = colonnes;
        this.ordre = ordre;
        this.obligatoire=obligatoire;
        this.condition = condition;
        this.idCampagne = Objects.requireNonNull(idCampagne, "idCampagne obligatoire");
    }

    // ------------------------------------------------------------
    // 👉 Setter pour l’ID (injecté après save JPA)
    // ------------------------------------------------------------
    public void setId(Integer id) {
        this.id = id;
    }

    // ------------------------------------------------------------
    // 👉 Getters
    // ------------------------------------------------------------
    public Integer getId() {
        return id;
    }

    public String getLibelle() {
        return libelle;
    }

    public TypeQuestion getType() {
        return type;
    }

    public List<String> getPropositions() {
        return propositions;
    }

    public List<String> getLignes() { return lignes; }
    public List<String> getColonnes() { return colonnes; }
    public Integer getOrdre() {
        return ordre;
    }

    public ConditionQuestion getCondition() {
        return condition;
    }

    public void setCondition(ConditionQuestion condition) {
        this.condition = condition;
    }

    public Integer getIdCampagne() {
        return idCampagne;
    }

    public boolean isObligatoire() {
        return obligatoire;
    }

    public void setObligatoire(boolean obligatoire) {
        this.obligatoire = obligatoire;
    }
}
