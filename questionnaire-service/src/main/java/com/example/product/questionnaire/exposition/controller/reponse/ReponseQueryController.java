package com.example.product.questionnaire.exposition.controller.reponse;

import com.example.product.questionnaire.application.service.reponse.ReponseQueryService;
import com.example.product.questionnaire.exposition.controller.reponse.dto.QuestionAvecReponsesResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/campagnes")
public class ReponseQueryController {

    private final ReponseQueryService reponseQueryService;

    public ReponseQueryController(ReponseQueryService reponseQueryService) {
        this.reponseQueryService = reponseQueryService;
    }

    @GetMapping("/{idCampagne}/questions-reponses")
    public ResponseEntity<List<QuestionAvecReponsesResponse>> listerQuestionsEtReponses(
            @PathVariable("idCampagne") Integer idCampagne) {
        return ResponseEntity.ok(
                reponseQueryService.listerQuestionsEtReponses(idCampagne)
                        .stream()
                        .map(QuestionAvecReponsesResponse::fromApplication)
                        .toList());
    }
}