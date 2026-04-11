package com.example.product.exposition.controller.campagne;


import com.example.product.application.service.campagne.CampagneService;
import com.example.product.domain.Campagne;
import com.example.product.domain.CampagneId;
import com.example.product.exposition.controller.campagne.dto.CampagneResponse;
import com.example.product.exposition.controller.campagne.dto.CreateCampagneRequest;
import org.springframework.web.bind.annotation.*;


import java.util.List;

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
    @GetMapping("/{id}")
    public CampagneResponse getById(@PathVariable String id) {
        Campagne campagne = campagneService.recupererCampagne(new CampagneId(id))
                .orElseThrow(() -> new RuntimeException("Campagne introuvable"));
        return CampagneResponse.fromDomain(campagne);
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
        campagneService.publierCampagne(new CampagneId(id));
    }
}