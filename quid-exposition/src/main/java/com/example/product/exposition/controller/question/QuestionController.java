package com.example.product.exposition.controller.question;


import com.example.product.application.service.question.CreateQuestionCommand;
import com.example.product.application.service.question.QuestionService;
import com.example.product.domain.question.Question;
import com.example.product.exposition.controller.question.dto.CreateQuestionRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/campagnes/{idCampagne}/questions")
public class QuestionController {

    private final QuestionService questionService;

    public QuestionController(QuestionService questionService) {
        this.questionService = questionService;
    }

    // ------------------------------------------------------------
    //   POST : créer toutes les questions d'une campagne
    // ------------------------------------------------------------
    @PostMapping
    public ResponseEntity<List<Question>> creerQuestions(
            @PathVariable("idCampagne") Integer idCampagne,
            @RequestBody List<CreateQuestionRequest> request
    ) {
        List<CreateQuestionCommand> commands = request.stream()
                .map(CreateQuestionRequest::toCommand)
                .toList();

        List<Question> questions = questionService.creerQuestionsPourCampagne(idCampagne, commands);
        return ResponseEntity.ok(questions);
    }

    // ------------------------------------------------------------
    //   GET : récupérer toutes les questions d'une campagne
    // ------------------------------------------------------------
    @GetMapping
    public ResponseEntity<List<Question>> recupererQuestions(
            @PathVariable Integer idCampagne
    ) {
        return ResponseEntity.ok(questionService.recupererQuestions(idCampagne));
    }

    // ------------------------------------------------------------
    //   GET : récupérer une question
    // ------------------------------------------------------------
    @GetMapping("/{idQuestion}")
    public ResponseEntity<Question> recupererQuestion(
            @PathVariable Integer idQuestion
    ) {
        return questionService.recupererQuestion(idQuestion)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ------------------------------------------------------------
    //   DELETE : supprimer une question
    // ------------------------------------------------------------
    @DeleteMapping("/{idQuestion}")
    public ResponseEntity<Void> supprimerQuestion(
            @PathVariable Integer idQuestion
    ) {
        questionService.supprimerQuestion(idQuestion);
        return ResponseEntity.noContent().build();
    }
}
