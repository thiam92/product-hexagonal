package com.example.product.campagne.application.service.campagne;

import com.example.product.campagne.domain.Campagne;
import com.example.product.campagne.domain.CampagneId;
import com.example.product.campagne.domain.port.CampagneRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.UUID;

@Service
public class CampagneService {

    private final CampagneRepository campagneRepository;

    public CampagneService(CampagneRepository campagneRepository) {
        this.campagneRepository = campagneRepository;
    }

    // -----------------------------
    //   USE CASES
    // -----------------------------

    public Campagne creerCampagne(String titre, String description, LocalDateTime dateExpiration) {
        Campagne campagne = new Campagne(
                titre,
                description,
                dateExpiration
        );

        campagneRepository.save(campagne);
        return campagne;
    }

    public Optional<Campagne> recupererCampagne(Integer id) {
        return Optional.ofNullable(campagneRepository.findById(id).orElseThrow(() -> new NoSuchElementException("Campagne introuvable")));
    }

    public List<Campagne> listerCampagnes() {
        return campagneRepository.findAll();
    }

    public void supprimerCampagne(CampagneId id) {
        campagneRepository.delete(id);
    }

    public void publierCampagne(Integer id) {
        Campagne campagne = campagneRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Campagne introuvable"));

        campagne.publier();
        campagneRepository.save(campagne);
    }

    public boolean estExpiree(Integer id) {
        return campagneRepository.findById(id)
                .map(Campagne::estExpiree)
                .orElse(false);
    }
}
