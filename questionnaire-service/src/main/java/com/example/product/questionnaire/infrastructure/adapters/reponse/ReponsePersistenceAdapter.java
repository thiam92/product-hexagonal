package com.example.product.questionnaire.infrastructure.adapters.reponse;


import com.example.product.questionnaire.domain.port.response.ReponseRepository;
import com.example.product.questionnaire.domain.reponse.Reponse;
import com.example.product.questionnaire.infrastructure.jpa.reponse.ReponseMapper;
import com.example.product.questionnaire.infrastructure.jpa.reponse.SpringDataReponseRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class ReponsePersistenceAdapter implements ReponseRepository {

    private final SpringDataReponseRepository jpaRepository;
    private final ReponseMapper mapper;

    public ReponsePersistenceAdapter(SpringDataReponseRepository jpaRepository,
                                     ReponseMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public void save(Reponse reponse) {
        var entity = mapper.toEntity(reponse);
        var saved = jpaRepository.save(entity);
        reponse.setId(saved.getId());
    }

    @Override
    public void saveAll(List<Reponse> reponses) {
        var entities = reponses.stream()
                .map(mapper::toEntity)
                .toList();

        var savedEntities = jpaRepository.saveAll(entities);

        // Mise à jour des IDs dans le domaine
        for (int i = 0; i < reponses.size(); i++) {
            reponses.get(i).setId(savedEntities.get(i).getId());
        }
    }

    @Override
    public Optional<Reponse> findById(Integer idReponse) {
        return jpaRepository.findById(idReponse)
                .map(mapper::toDomain);
    }

    @Override
    public List<Reponse> findByIdQuestion(Integer idQuestion) {
        return jpaRepository.findByIdQuestion(idQuestion).stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public List<Reponse> findByIdQuestionIn(List<Integer> idsQuestions) {
        return jpaRepository.findByIdQuestionIn(idsQuestions).stream()
                .map(mapper::toDomain)
                .toList();
    }
}