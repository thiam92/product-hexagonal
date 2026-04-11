package com.example.product.infrastructure.adapters.campagne;

import com.example.product.domain.Campagne;
import com.example.product.domain.CampagneId;
import com.example.product.domain.port.CampagneRepository;
import com.example.product.infrastructure.jpa.campagne.CampagneEntity;
import com.example.product.infrastructure.jpa.campagne.CampagneMapper;
import com.example.product.infrastructure.jpa.campagne.SpringDataCampagneRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class CampagnePersistenceAdapter implements CampagneRepository {

    private final SpringDataCampagneRepository repository;
    private final CampagneMapper mapper;

    public CampagnePersistenceAdapter(SpringDataCampagneRepository repository,
                                      CampagneMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public void save(Campagne campagne) {
        CampagneEntity entity = mapper.toEntity(campagne);
        CampagneEntity saved = repository.save(entity);
        campagne.setId(saved.getId());
    }

    @Override
    public Optional<Campagne> findById(CampagneId id) {
        return repository.findById(Long.valueOf(id.value()))
                .map(mapper::toDomain);
    }

    @Override
    public List<Campagne> findAll() {
        return repository.findAll()
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public void delete(CampagneId id) {
        repository.deleteById(Long.valueOf(id.value()));
    }

    @Override
    public boolean existsById(CampagneId id) {
        return repository.existsById(Long.valueOf(id.value()));
    }
}