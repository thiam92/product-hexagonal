package com.example.product.campagne.exposition.controller.campagne;


import com.example.product.campagne.application.service.campagne.CampagneService;
import com.example.product.campagne.domain.Campagne;
import com.example.product.campagne.domain.CampagneId;
import com.example.product.campagne.exposition.controller.campagne.dto.CampagneResponse;
import com.example.product.campagne.exposition.controller.campagne.dto.CreateCampagneRequest;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.*;


import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/campagnes")
public class CampagneController {

    private final CampagneService campagneService;

    public CampagneController(CampagneService campagneService) {
        this.campagneService = campagneService;
    }

    // -----------------------------------------
    //   CRÉER UNE CAMPAGNE
    // -----------------------------------------
    @PostMapping
    public CampagneResponse create(@RequestBody CreateCampagneRequest request) {
        Campagne campagne = campagneService.creerCampagne(
                request.titre(),
                request.description(),
                request.dateExpiration()
        );
        return CampagneResponse.fromDomain(campagne);
    }

    // -----------------------------------------
    //   RÉCUPÉRER UNE CAMPAGNE
    // -----------------------------------------
    @Operation(summary = "Récupérer une campagne par son ID")
    @GetMapping("/search/{id}")
    public CampagneResponse getById(@PathVariable("id") Integer id) {
        Optional<Campagne> campagne = campagneService.recupererCampagne(id);
        return CampagneResponse.fromDomain(campagne.get());
    }

    // -----------------------------------------
    //   LISTER LES CAMPAGNES
    // -----------------------------------------
    @GetMapping
    public List<CampagneResponse> list() {
        return campagneService.listerCampagnes()
                .stream()
                .map(CampagneResponse::fromDomain)
                .toList();
    }

    // -----------------------------------------
    //   SUPPRIMER UNE CAMPAGNE
    // -----------------------------------------
    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        campagneService.supprimerCampagne(new CampagneId(id));
    }

    // -----------------------------------------
    //   PUBLIER UNE CAMPAGNE
    // -----------------------------------------
    @PostMapping("/{id}/publier")
    public void publier(@PathVariable String id) {
        campagneService.publierCampagne(Integer.valueOf(id));
    }


}