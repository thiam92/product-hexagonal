package com.example.product.domain.port;

import com.example.product.domain.Campagne;
import com.example.product.domain.CampagneId;

import java.util.List;
import java.util.Optional;

public interface CampagneRepository {
    void save(Campagne campagne);

    Optional<Campagne> findById(CampagneId id);

    List<Campagne> findAll();

    void delete(CampagneId id);

    boolean existsById(CampagneId id);
}
