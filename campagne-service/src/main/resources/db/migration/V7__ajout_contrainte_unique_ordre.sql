ALTER TABLE question
    ADD CONSTRAINT uq_question_ordre UNIQUE (id_campagne, ordre);