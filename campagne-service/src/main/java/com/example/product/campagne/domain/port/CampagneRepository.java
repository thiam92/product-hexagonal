package com.example.product.campagne.domain.port;

import com.example.product.campagne.domain.Campagne;
import com.example.product.campagne.domain.CampagneId;

import java.util.List;
import java.util.Optional;

public interface CampagneRepository {
    void save(Campagne campagne);

    Optional<Campagne> findById(Integer id);

    List<Campagne> findAll();

    void delete(CampagneId id);

    boolean existsById(Integer id);
}
