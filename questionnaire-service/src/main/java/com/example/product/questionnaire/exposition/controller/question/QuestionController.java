package com.example.product.questionnaire.exposition.controller.question;

import com.example.product.questionnaire.application.service.question.CreateQuestionCommand;
import com.example.product.questionnaire.application.service.question.QuestionService;
import com.example.product.questionnaire.exposition.controller.question.dto.CreateQuestionRequest;
import com.example.product.questionnaire.exposition.controller.question.dto.QuestionResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/campagnes/{idCampagne}/questions")
public class QuestionController {

    private final QuestionService questionService;

    public QuestionController(QuestionService questionService) {
        this.questionService = questionService;
    }

    // ------------------------------------------------------------
    // POST : créer toutes les questions d'une campagne
    // ------------------------------------------------------------
    @PostMapping
    public ResponseEntity<List<QuestionResponse>> creerQuestions(
            @PathVariable("idCampagne") Integer idCampagne,
            @RequestBody List<CreateQuestionRequest> request) {
        List<CreateQuestionCommand> commands = request.stream()
                .map(CreateQuestionRequest::toCommand)
                .toList();

        List<QuestionResponse> questions = questionService.creerQuestionsPourCampagne(idCampagne, commands)
                .stream()
                .map(QuestionResponse::fromDomain)
                .toList();
        return ResponseEntity.ok(questions);
    }

    // ------------------------------------------------------------
    // GET : récupérer toutes les questions d'une campagne
    // ------------------------------------------------------------
    @GetMapping
    public ResponseEntity<List<QuestionResponse>> recupererQuestions(
            @PathVariable("idCampagne") Integer idCampagne) {
        return ResponseEntity.ok(
                questionService.recupererQuestions(idCampagne)
                        .stream()
                        .map(QuestionResponse::fromDomain)
                        .toList());
    }

    // ------------------------------------------------------------
    // GET : récupérer une question
    // ------------------------------------------------------------
    @GetMapping("/{idQuestion}")
    public ResponseEntity<QuestionResponse> recupererQuestion(
            @PathVariable("idQuestion") Integer idQuestion) {
        return questionService.recupererQuestion(idQuestion)
                .map(QuestionResponse::fromDomain)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ------------------------------------------------------------
    // DELETE : supprimer une question
    // ------------------------------------------------------------
    @DeleteMapping("/{idQuestion}")
    public ResponseEntity<Void> supprimerQuestion(
            @PathVariable("idQuestion") Integer idQuestion) {
        questionService.supprimerQuestion(idQuestion);
        return ResponseEntity.noContent().build();
    }
}
