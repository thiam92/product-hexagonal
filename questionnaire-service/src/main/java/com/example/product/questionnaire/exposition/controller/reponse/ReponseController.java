package com.example.product.questionnaire.exposition.controller.reponse;

import com.example.product.questionnaire.application.service.reponse.RepondreQuestionCommand;
import com.example.product.questionnaire.application.service.reponse.ReponseService;
import com.example.product.questionnaire.exposition.controller.reponse.dto.ReponseRequest;
import com.example.product.questionnaire.exposition.controller.reponse.dto.ReponseResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping
public class ReponseController {

        private final ReponseService reponseService;

        public ReponseController(ReponseService reponseService) {
                this.reponseService = reponseService;
        }

        /**
         * Enregistrer une liste de réponses
         */
        @PostMapping("/reponses")
        public ResponseEntity<Void> enregistrerReponses(
                        @RequestBody List<ReponseRequest> request) {
                List<RepondreQuestionCommand> commands = request.stream()
                                .map(r -> new RepondreQuestionCommand(r.idQuestion(), r.reponse()))
                                .toList();

                reponseService.enregistrerReponses(commands);

                return ResponseEntity.ok().build();
        }

        /**
         * Récupérer toutes les réponses d'une campagne
         */
        @GetMapping("/campagnes/{idCampagne}/reponses")
        public ResponseEntity<List<ReponseResponse>> recupererReponsesParCampagne(
                        @PathVariable("idCampagne") Integer idCampagne) {
                return ResponseEntity.ok(
                                reponseService.recupererReponsesParCampagne(idCampagne)
                                                .stream()
                                                .map(ReponseResponse::fromDomain)
                                                .toList());
        }

        /**
         * Récupérer les réponses d'une question
         */
        @GetMapping("/questions/{idQuestion}/reponses")
        public ResponseEntity<List<ReponseResponse>> recupererReponsesParQuestion(
                        @PathVariable("idQuestion") Integer idQuestion) {
                return ResponseEntity.ok(
                                reponseService.recupererReponsesParQuestion(idQuestion)
                                                .stream()
                                                .map(ReponseResponse::fromDomain)
                                                .toList());
        }
}
