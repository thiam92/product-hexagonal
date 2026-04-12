package com.example.product.domain;


import com.example.product.domain.question.Question;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Campagne {
    private Integer id;
    private String titre;
    private String description;
    private LocalDateTime dateCreation;
    private LocalDateTime dateExpiration;
    private StatutCampagne statut;
    private final List<Question> questions = new ArrayList<>();
    private final List<Cible> cibles = new ArrayList<>();
    public Campagne(String titre,
                    String description,
                    LocalDateTime dateExpiration) {

        this.titre = Objects.requireNonNull(titre);
        this.description = description;
        this.dateCreation = LocalDateTime.now();
        this.dateExpiration = dateExpiration;
        this.statut = StatutCampagne.BROUILLON;
    }


    public Campagne(Integer id,String titre,
                    String description,
                    LocalDateTime dateExpiration) {
        this.id = id;
        this.titre = Objects.requireNonNull(titre);
        this.description = description;
        this.dateCreation = LocalDateTime.now();
        this.dateExpiration = dateExpiration;
        this.statut = StatutCampagne.BROUILLON;
    }

    public Campagne(String titre, String description, LocalDateTime dateCreation, LocalDateTime dateExpiration, StatutCampagne statut) {
        this.titre = titre;
        this.description = description;
        this.dateCreation = dateCreation;
        this.dateExpiration = dateExpiration;
        this.statut = statut;
    }
// -----------------------------
    // RÈGLES MÉTIER
    // -----------------------------

    public void publier() {
        if (questions.isEmpty()) {
            throw new IllegalStateException("Impossible de publier une campagne sans questions");
        }
        this.statut = StatutCampagne.PUBLIEE;
    }

    public boolean estExpiree() {
        return dateExpiration != null && LocalDateTime.now().isAfter(dateExpiration);
    }

    public void ajouterQuestion(Question question) {
        if (estExpiree()) {
            throw new IllegalStateException("Impossible d'ajouter une question à une campagne expirée");
        }
        questions.add(question);
    }

    public void ajouterCible(Cible cible) {
        if (estExpiree()) {
            throw new IllegalStateException("Impossible d'ajouter une cible à une campagne expirée");
        }
        cibles.add(cible);
    }

    // -----------------------------
    // GETTERS
    // -----------------------------

    public Integer getId() {
        return id;
    }

    public String getTitre() {
        return titre;
    }

    public String getDescription() {
        return description;
    }

    public LocalDateTime getDateCreation() {
        return dateCreation;
    }

    public LocalDateTime getDateExpiration() {
        return dateExpiration;
    }

    public StatutCampagne getStatut() {
        return statut;
    }

    public List<Question> getQuestions() {
        return List.copyOf(questions);
    }

    public List<Cible> getCibles() {
        return List.copyOf(cibles);
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setDateCreation(LocalDateTime dateCreation) {
        this.dateCreation = dateCreation;
    }

    public void setDateExpiration(LocalDateTime dateExpiration) {
        this.dateExpiration = dateExpiration;
    }

    public void setStatut(StatutCampagne statut) {
        this.statut = statut;
    }
}
