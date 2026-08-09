DROP TABLE reponse_question;
DROP TABLE reponse_utilisateur;
DROP TABLE option_reponse;
CREATE TABLE reponse (
                         id_reponse INT AUTO_INCREMENT PRIMARY KEY,
                         id_question INT NOT NULL,
                         valeur JSON NOT NULL,
                         FOREIGN KEY (id_question) REFERENCES question(id_question) ON DELETE CASCADE
);
ALTER TABLE reponse
    ADD COLUMN id_cible INT NOT NULL AFTER id_question,
    ADD COLUMN date_reponse TIMESTAMP DEFAULT CURRENT_TIMESTAMP AFTER valeur,
    ADD CONSTRAINT fk_reponse_cible
        FOREIGN KEY (id_cible) REFERENCES cible(id_cible) ON DELETE CASCADE;
