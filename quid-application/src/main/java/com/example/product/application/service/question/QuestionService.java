package com.example.product.application.service.question;

import com.example.product.domain.port.CampagneRepository;
import com.example.product.domain.port.question.QuestionRepository;
import com.example.product.domain.question.ConditionQuestion;
import com.example.product.domain.question.Question;

import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class QuestionService {

    private final QuestionRepository questionRepository;

    private final CampagneRepository campagneRepository;

    public QuestionService(QuestionRepository questionRepository, CampagneRepository campagneRepository) {
        this.questionRepository = questionRepository;
        this.campagneRepository = campagneRepository;
    }

    // ------------------------------------------------------------
    //   USE CASE : Créer toutes les questions d'une campagne
    // ------------------------------------------------------------
    public List<Question> creerQuestionsPourCampagne(
            Integer idCampagne,
            List<CreateQuestionCommand> commandes
    ) {
        if (!campagneRepository.existsById(idCampagne)) {
            throw new NoSuchElementException("La campagne " + idCampagne + " n'existe pas");
        }
        // 1. Convertir commandes → objets métier (sans condition résolue)
        List<Question> questions = commandes.stream()
                .map(cmd -> new Question(
                        cmd.libelle(),
                        cmd.type(),
                        cmd.propositions(),
                        cmd.lignes(),
                        cmd.colonnes(),
                        cmd.ordre(),
                        null ,// condition résolue plus tard
                        idCampagne
                ))
                .toList();

        // 2. Sauvegarder une première fois pour obtenir les IDs
        questionRepository.saveAll(questions);

        // 3. Construire map ordre → ID
        Map<Integer, Integer> ordreToId = new HashMap<>();
        for (Question q : questions) {
            ordreToId.put(q.getOrdre(), q.getId());
        }

        // 4. Résoudre les conditions
        for (int i = 0; i < commandes.size(); i++) {
            CreateQuestionCommand cmd = commandes.get(i);
            Question q = questions.get(i);

            if (cmd.condition() != null) {
                Integer sourceOrdre = cmd.condition().questionSourceOrdre();
                Integer sourceId = ordreToId.get(sourceOrdre);

                q.setCondition(new ConditionQuestion(
                        sourceId,
                        cmd.condition().ligne(),
                        cmd.condition().valeurAttendue()
                ));
            }
        }

        // 5. Sauvegarde finale avec conditions résolues
        questionRepository.saveAll(questions);

        return questions;
    }

    // ------------------------------------------------------------
    //   USE CASE : Récupérer les questions d'une campagne
    // ------------------------------------------------------------
    public List<Question> recupererQuestions(Integer idCampagne) {
        return questionRepository.findByCampagneId(idCampagne);
    }

    // ------------------------------------------------------------
    //   USE CASE : Récupérer une question
    // ------------------------------------------------------------
    public Optional<Question> recupererQuestion(Integer id) {
        return questionRepository.findById(id);
    }

    // ------------------------------------------------------------
    //   USE CASE : Supprimer une question
    // ------------------------------------------------------------
    public void supprimerQuestion(Integer id) {
        questionRepository.deleteById(id);
    }

    // ------------------------------------------------------------
    //   USE CASE : Vérifier existence
    // ------------------------------------------------------------
    public boolean existe(Integer id) {
        return questionRepository.existsById(id);
    }
}
