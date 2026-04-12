package com.example.product.domain.port.question;

import com.example.product.domain.question.Question;

import java.util.List;
import java.util.Optional;

public interface QuestionRepository {

    void saveAll(List<Question> questions);

    Optional<Question> findById(Integer id);

    List<Question> findByCampagneId(Integer idCampagne);

    void deleteById(Integer id);

    boolean existsById(Integer id);
}
