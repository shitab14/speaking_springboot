-- Idempotent schema for the Speaking skill (ADR0000 section 2.3). Runs on every start.

CREATE TABLE IF NOT EXISTS users (
    id           BIGSERIAL PRIMARY KEY,
    username     VARCHAR(100) NOT NULL UNIQUE,
    display_name VARCHAR(150) NOT NULL,
    created_at   TIMESTAMP    NOT NULL DEFAULT now()
);

CREATE TABLE IF NOT EXISTS speaking_test_materials (
    id                          BIGSERIAL PRIMARY KEY,
    test_type                   VARCHAR(40)  NOT NULL
        CHECK (test_type IN ('READ_ALOUD', 'COMPREHENSION', 'OPEN_RESPONSE_200_WORDS')),
    title                       VARCHAR(200) NOT NULL,
    prompt_text                 TEXT         NOT NULL,
    questions_json              JSONB,
    expected_word_count         INT,
    baseline_completion_seconds INT          NOT NULL,
    created_at                  TIMESTAMP    NOT NULL DEFAULT now()
);

-- Latest score per user and material; a re-attempt overrides the row.
CREATE TABLE IF NOT EXISTS speaking_test_scores (
    id                      BIGSERIAL PRIMARY KEY,
    user_id                 BIGINT       NOT NULL REFERENCES users (id),
    test_material_id        BIGINT       NOT NULL REFERENCES speaking_test_materials (id),
    test_type               VARCHAR(40)  NOT NULL,
    accuracy_percentage     DECIMAL(5,2) NOT NULL,
    grammar_percentage      DECIMAL(5,2) NOT NULL,
    completion_time_seconds INT          NOT NULL,
    attempt_count           INT          NOT NULL DEFAULT 1,
    updated_at              TIMESTAMP    NOT NULL DEFAULT now(),
    CONSTRAINT uq_speaking_scores_user_material UNIQUE (user_id, test_material_id)
);

-- One row per user per day; drives the Consistency % metric.
CREATE TABLE IF NOT EXISTS daily_activity_logs (
    id                    BIGSERIAL PRIMARY KEY,
    user_id               BIGINT NOT NULL REFERENCES users (id),
    activity_date         DATE   NOT NULL,
    tests_completed_count INT    NOT NULL DEFAULT 0,
    CONSTRAINT uq_daily_activity_user_date UNIQUE (user_id, activity_date)
);

-- ADR0001: version timestamp and card styling used by the mobile app.
-- ALTER ... IF NOT EXISTS keeps databases created before ADR0001 working.
ALTER TABLE speaking_test_materials ADD COLUMN IF NOT EXISTS updated_at TIMESTAMP NOT NULL DEFAULT now();
ALTER TABLE speaking_test_materials ADD COLUMN IF NOT EXISTS card_background_color VARCHAR(9) NOT NULL DEFAULT '#000000';
ALTER TABLE speaking_test_materials ADD COLUMN IF NOT EXISTS card_background_image_url TEXT;
ALTER TABLE speaking_test_materials ADD COLUMN IF NOT EXISTS card_margin_color VARCHAR(9) NOT NULL DEFAULT '#E85243';
ALTER TABLE speaking_test_materials ADD COLUMN IF NOT EXISTS card_title_color VARCHAR(9) NOT NULL DEFAULT '#FFFFFF';

-- ADR0002: localized title and instructions, one row per material and language.
-- speaking_test_materials.title stays as the English default / fallback.
CREATE TABLE IF NOT EXISTS speaking_test_material_translations (
    material_id   BIGINT       NOT NULL REFERENCES speaking_test_materials (id),
    language_code VARCHAR(5)   NOT NULL CHECK (language_code IN ('en', 'nb')),
    title         VARCHAR(200) NOT NULL,
    instructions  TEXT         NOT NULL,
    updated_at    TIMESTAMP    NOT NULL DEFAULT now(),
    PRIMARY KEY (material_id, language_code)
);
