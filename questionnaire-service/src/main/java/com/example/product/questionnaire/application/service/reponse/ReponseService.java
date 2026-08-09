package com.example.product.questionnaire.application.service.reponse;

import com.example.product.questionnaire.domain.port.question.QuestionRepository;
import com.example.product.questionnaire.domain.port.response.ReponseRepository;
import com.example.product.questionnaire.domain.reponse.Reponse;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class ReponseService {

    private final ReponseRepository reponseRepository;
    private final QuestionRepository questionRepository;
    public ReponseService(ReponseRepository reponseRepository,
                          QuestionRepository questionRepository) {
        this.reponseRepository = reponseRepository;
        this.questionRepository = questionRepository;
    }

    /**
     * Enregistrer plusieurs réponses d'un coup
     */
    public void enregistrerReponses(List<RepondreQuestionCommand> commandes) {

        for (var cmd : commandes) {
            // Vérifier que la question existe
            if (!questionRepository.existsById(cmd.idQuestion())) {
                throw new NoSuchElementException("La question \" +" + cmd.idQuestion() + " n'existe pas");
            }
            Reponse reponse = new Reponse(cmd.idQuestion(), cmd.reponse());
            reponseRepository.save(reponse);
        }
    }

    /**
     * Récupérer les réponses d'une question
     */
    public List<Reponse> recupererReponsesParQuestion(Integer idQuestion) {
        return reponseRepository.findByIdQuestion(idQuestion);
    }

    /**
     * Récupérer toutes les réponses d'une campagne
     */
    public List<Reponse> recupererReponsesParCampagne(Integer idCampagne) {
        var questions = questionRepository.findByCampagneId(idCampagne);

        var idsQuestions = questions.stream()
                .map(q -> q.getId())
                .toList();

        return reponseRepository.findByIdQuestionIn(idsQuestions);
    }
}