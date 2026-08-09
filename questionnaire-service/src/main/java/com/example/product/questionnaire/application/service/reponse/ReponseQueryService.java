package com.example.product.questionnaire.application.service.reponse;

import com.example.product.questionnaire.application.service.question.QuestionService;
import com.example.product.questionnaire.domain.port.response.ReponseRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReponseQueryService {

    private final QuestionService questionService;
    private final ReponseRepository reponseRepository;

    public ReponseQueryService(QuestionService questionService,
                               ReponseRepository reponseRepository) {
        this.questionService = questionService;
        this.reponseRepository = reponseRepository;
    }

    public List<QuestionAvecReponsesResponse> listerQuestionsEtReponses(Integer idCampagne) {

        var questions = questionService.recupererQuestions(idCampagne);

        var idsQuestions = questions.stream()
                .map(q -> q.getId())
                .toList();

        var reponses = reponseRepository.findByIdQuestionIn(idsQuestions);

        return questions.stream()
                .map(q -> {
                    var reps = reponses.stream()
                            .filter(r -> r.getIdQuestion().equals(q.getId()))
                            .map(r -> new ReponseItem(
                                    r.getId(),
                                    r.getValeur(),
                                    r.getDateReponse() != null ? r.getDateReponse().toString() : null
                            ))
                            .toList();

                    return new QuestionAvecReponsesResponse(
                            q.getId(),
                            q.getLibelle(),
                            q.getType().name(),
                            q.getPropositions(),
                            q.getLignes(),
                            q.getColonnes(),
                            q.isObligatoire(),
                            q.getOrdre(),
                            reps
                    );
                })
                .toList();
    }
}