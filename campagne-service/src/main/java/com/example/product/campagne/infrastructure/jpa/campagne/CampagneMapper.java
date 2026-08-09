package com.example.product.campagne.infrastructure.jpa.campagne;


import com.example.product.campagne.domain.Campagne;
import org.springframework.stereotype.Component;

@Component
public class CampagneMapper {

    public CampagneEntity toEntity(Campagne campagne) {
        CampagneEntity entity = new CampagneEntity();
        entity.setId(campagne.getId() == null ? null : campagne.getId());
   //     entity.setId(campagne.getId());
        entity.setTitre(campagne.getTitre());
        entity.setDescription(campagne.getDescription());
        entity.setDateCreation(campagne.getDateCreation());
        entity.setDateExpiration(campagne.getDateExpiration());
        entity.setStatut(campagne.getStatut().name());
        return entity;
    }

    public Campagne toDomain(CampagneEntity entity) {
        return new Campagne(
                entity.getId(),
                entity.getTitre(),
                entity.getDescription(),
                entity.getDateExpiration()
        );
    }
}
