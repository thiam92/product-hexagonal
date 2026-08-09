package com.example.product.questionnaire.infrastructure.jpa.reponse;

import com.example.product.questionnaire.domain.reponse.Reponse;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;

@Component
public class ReponseMapper {

    private final ObjectMapper mapper = new ObjectMapper();

    public ReponseEntity toEntity(Reponse domain) {
        ReponseEntity e = new ReponseEntity();
        e.setIdQuestion(domain.getIdQuestion());
        try {
            e.setValeur(mapper.writeValueAsString(domain.getValeur()));
        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }
        return e;
    }

    public Reponse toDomain(ReponseEntity e) {
        try {
            Object valeur = mapper.readValue(e.getValeur(), Object.class);
            return new Reponse(e.getId(),e.getIdQuestion(), valeur);
        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }
    }
}
