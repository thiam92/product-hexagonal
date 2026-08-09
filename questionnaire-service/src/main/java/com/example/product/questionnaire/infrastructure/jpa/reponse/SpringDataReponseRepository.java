package com.example.product.questionnaire.infrastructure.jpa.reponse;

import com.example.product.questionnaire.infrastructure.jpa.reponse.ReponseEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SpringDataReponseRepository extends JpaRepository<ReponseEntity, Integer> {

    List<ReponseEntity> findByIdQuestion(Integer idQuestion);

    List<ReponseEntity> findByIdQuestionIn(List<Integer> idsQuestions);
}