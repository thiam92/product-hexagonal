ALTER TABLE question
    ADD COLUMN lignes JSON NULL AFTER propositions,
    ADD COLUMN colonnes JSON NULL AFTER lignes,
    ADD COLUMN condition_ligne VARCHAR(255) NULL AFTER condition_question_id;