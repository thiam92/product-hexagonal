ALTER TABLE QUESTION
    ADD COLUMN condition_question_id INT NULL,
ADD COLUMN condition_valeur VARCHAR(255) NULL,
ADD CONSTRAINT fk_condition_question
    FOREIGN KEY (condition_question_id) REFERENCES QUESTION(id_question)
    ON DELETE SET NULL;

ALTER TABLE QUESTION
    ADD COLUMN propositions JSON NULL;