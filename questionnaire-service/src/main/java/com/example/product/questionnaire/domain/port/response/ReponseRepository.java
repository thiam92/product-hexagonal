package com.example.product.questionnaire.domain.port.response;


import com.example.product.questionnaire.domain.reponse.Reponse;

import java.util.List;
import java.util.Optional;

public interface ReponseRepository {

    void save(Reponse reponse);

    void saveAll(List<Reponse> reponses);

    Optional<Reponse> findById(Integer idReponse);

    List<Reponse> findByIdQuestion(Integer idQuestion);

    List<Reponse> findByIdQuestionIn(List<Integer> idsQuestions);
}
