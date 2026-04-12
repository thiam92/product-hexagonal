package com.example.product.infrastructure.jpa.question;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SpringDataQuestionRepository extends JpaRepository<QuestionEntity, Integer> {
    List<QuestionEntity> findByIdCampagneOrderByOrdreAsc(Integer idCampagne);
}
