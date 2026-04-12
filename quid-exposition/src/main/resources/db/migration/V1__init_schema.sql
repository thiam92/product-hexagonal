-- ============================================
--   TABLE : CAMPAGNE
-- ============================================
CREATE TABLE CAMPAGNE (
                          id_campagne        INT AUTO_INCREMENT PRIMARY KEY,
                          titre              VARCHAR(255) NOT NULL,
                          description        TEXT,
                          date_creation      DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
                          date_expiration    DATETIME,
                          statut             VARCHAR(50) NOT NULL
);

-- ============================================
--   TABLE : QUESTION
-- ============================================
CREATE TABLE QUESTION (
                          id_question        INT AUTO_INCREMENT PRIMARY KEY,
                          libelle            VARCHAR(255) NOT NULL,
                          type_question      VARCHAR(50) NOT NULL,
                          ordre              INT NOT NULL,
                          obligatoire        BOOLEAN NOT NULL DEFAULT FALSE,
                          id_campagne        INT NOT NULL,
                          CONSTRAINT fk_question_campagne
                              FOREIGN KEY (id_campagne) REFERENCES CAMPAGNE(id_campagne)
                                  ON DELETE CASCADE
);

-- ============================================
--   TABLE : OPTION_REPONSE
-- ============================================
CREATE TABLE OPTION_REPONSE (
                                id_option          INT AUTO_INCREMENT PRIMARY KEY,
                                label              VARCHAR(255) NOT NULL,
                                valeur             VARCHAR(255) NOT NULL,
                                id_question        INT NOT NULL,
                                CONSTRAINT fk_option_question
                                    FOREIGN KEY (id_question) REFERENCES QUESTION(id_question)
                                        ON DELETE CASCADE
);

-- ============================================
--   TABLE : CIBLE
-- ============================================
CREATE TABLE CIBLE (
                       id_cible           INT AUTO_INCREMENT PRIMARY KEY,
                       email              VARCHAR(255),
                       telephone          VARCHAR(50),
                       nom                VARCHAR(255),
                       id_campagne        INT NOT NULL,
                       token_acces        VARCHAR(255) UNIQUE NOT NULL,
                       date_envoi         DATETIME,
                       date_acces         DATETIME,
                       CONSTRAINT fk_cible_campagne
                           FOREIGN KEY (id_campagne) REFERENCES CAMPAGNE(id_campagne)
                               ON DELETE CASCADE
);

-- ============================================
--   TABLE : REPONSE_UTILISATEUR
-- ============================================
CREATE TABLE REPONSE_UTILISATEUR (
                                     id_reponse         INT AUTO_INCREMENT PRIMARY KEY,
                                     date_reponse       DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
                                     id_cible           INT NOT NULL,
                                     id_campagne        INT NOT NULL,
                                     CONSTRAINT fk_reponse_cible
                                         FOREIGN KEY (id_cible) REFERENCES CIBLE(id_cible)
                                             ON DELETE CASCADE,
                                     CONSTRAINT fk_reponse_campagne
                                         FOREIGN KEY (id_campagne) REFERENCES CAMPAGNE(id_campagne)
                                             ON DELETE CASCADE,
                                     CONSTRAINT unique_reponse_par_cible UNIQUE (id_cible, id_campagne)
);

-- ============================================
--   TABLE : REPONSE_QUESTION
-- ============================================
CREATE TABLE REPONSE_QUESTION (
                                  id_rep_question    INT AUTO_INCREMENT PRIMARY KEY,
                                  valeur             TEXT NOT NULL,
                                  id_reponse         INT NOT NULL,
                                  id_question        INT NOT NULL,
                                  CONSTRAINT fk_repq_reponse
                                      FOREIGN KEY (id_reponse) REFERENCES REPONSE_UTILISATEUR(id_reponse)
                                          ON DELETE CASCADE,
                                  CONSTRAINT fk_repq_question
                                      FOREIGN KEY (id_question) REFERENCES QUESTION(id_question)
                                          ON DELETE CASCADE
);
