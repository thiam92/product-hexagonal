package com.example.product.questionnaire.infrastructure.adapters.question;

import com.example.product.questionnaire.domain.port.question.QuestionRepository;
import com.example.product.questionnaire.domain.question.Question;
import com.example.product.questionnaire.infrastructure.jpa.question.QuestionEntity;
import com.example.product.questionnaire.infrastructure.jpa.question.QuestionMapper;
import com.example.product.questionnaire.infrastructure.jpa.question.SpringDataQuestionRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class QuestionPersistenceAdapter implements QuestionRepository {

    private final SpringDataQuestionRepository repository;
    private final QuestionMapper mapper;

    public QuestionPersistenceAdapter(SpringDataQuestionRepository repository,
                                      QuestionMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public void saveAll(List<Question> questions) {

        // Domain → Entity
        List<QuestionEntity> entities = questions.stream()
                .map(mapper::toEntity)
                .collect(Collectors.toList());

        // Save
        List<QuestionEntity> saved = repository.saveAll(entities);

        // Inject generated IDs back into domain
        for (int i = 0; i < questions.size(); i++) {
            questions.get(i).setId(saved.get(i).getId());
        }
    }

    @Override
    public Optional<Question> findById(Integer id) {
        return repository.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    public List<Question> findByCampagneId(Integer idCampagne) {
        return repository.findByIdCampagneOrderByOrdreAsc(idCampagne)
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteById(Integer id) {
        repository.deleteById(id);
    }

    @Override
    public boolean existsById(Integer id) {
        return repository.existsById(id);
    }
}