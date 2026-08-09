package com.example.product.questionnaire.application.service.question;

import com.example.product.questionnaire.domain.port.CampagneRepository;
import com.example.product.questionnaire.domain.port.question.QuestionRepository;
import com.example.product.questionnaire.domain.question.ConditionQuestion;
import com.example.product.questionnaire.domain.question.Question;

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


        // 1. Charger les questions existantes
        List<Question> questionsExistantes = questionRepository.findByCampagneId(idCampagne);

        // 3. Vérifier que les ordres n'existent pas déjà dans la base
        for (CreateQuestionCommand cmd : commandes) {
            boolean exists = questionsExistantes.stream()
                    .anyMatch(q -> q.getOrdre().equals(cmd.ordre()));

            if (exists) {
                throw new IllegalArgumentException(
                        "Impossible de créer la question : l'ordre " + cmd.ordre() +
                                " existe déjà dans la campagne " + idCampagne
                );
            }
        }

        // 2. Convertir commandes → objets métier (sans condition résolue)
        List<Question> nouvellesQuestions = commandes.stream()
                .map(cmd -> new Question(
                        cmd.libelle(),
                        cmd.type(),
                        cmd.propositions(),
                        cmd.lignes(),
                        cmd.colonnes(),
                        cmd.ordre(),
                        cmd.obligatoire(),
                        null,
                        idCampagne
                ))
                .toList();

        // 3. Sauvegarder les nouvelles questions pour obtenir leurs IDs
        questionRepository.saveAll(nouvellesQuestions);

        // 4. Construire map ordre → ID (questions existantes + nouvelles)
        Map<Integer, Integer> ordreToId = new HashMap<>();

        for (Question q : questionsExistantes) {
            ordreToId.put(q.getOrdre(), q.getId());
        }

        for (Question q : nouvellesQuestions) {
            ordreToId.put(q.getOrdre(), q.getId());
        }

        // 5. Résoudre les conditions
        for (int i = 0; i < commandes.size(); i++) {
            CreateQuestionCommand cmd = commandes.get(i);
            Question q = nouvellesQuestions.get(i);

            if (cmd.condition() != null) {
                Integer sourceOrdre = cmd.condition().questionSourceOrdre();
                Integer sourceId = ordreToId.get(sourceOrdre);

                if (sourceId == null) {
                    throw new IllegalArgumentException(
                            "Impossible de trouver une question avec l'ordre " + sourceOrdre
                    );
                }

                q.setCondition(new ConditionQuestion(
                        sourceId,
                        cmd.condition().ligne(),
                        cmd.condition().valeurAttendue()
                ));
            }
        }

        // 6. Sauvegarde finale
        questionRepository.saveAll(nouvellesQuestions);

        return nouvellesQuestions;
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
