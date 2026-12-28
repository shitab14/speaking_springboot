-- Dummy demo data (ADR0000, ADR0001). Idempotent: safe to run on every start.

-- Two seed users, matching the User01 / User02 buttons in the mobile app.
INSERT INTO users (id, username, display_name)
VALUES (1, 'user01', 'User01'),
       (2, 'user02', 'User02')
ON CONFLICT (id) DO UPDATE
    SET username = EXCLUDED.username,
        display_name = EXCLUDED.display_name;

-- Materials are upserted so existing databases pick up changes. updated_at only moves
-- when something actually changed: the app uses it as the "new version available" signal.
INSERT INTO speaking_test_materials
    (id, test_type, title, prompt_text, questions_json, expected_word_count, baseline_completion_seconds,
     card_background_color, card_background_image_url, card_margin_color, card_title_color)
VALUES
    (1, 'READ_ALOUD', 'Read Aloud: An Ordinary Day',
     'Jeg heter Anna og bor i Oslo. Hver morgen står jeg opp klokken sju, spiser frokost og tar bussen til jobb. Etter jobb liker jeg å gå en tur langs fjorden. I helgene besøker jeg ofte familien min i Bergen.',
     NULL, NULL, 60,
     '#000000', NULL, '#E85243', '#FFFFFF'),
    (2, 'COMPREHENSION', 'Comprehension: A Walk in the Forest',
     'Det er lørdag, og Erik skal på tur i skogen med hunden sin, Luna. Været er fint, og solen skinner. Han pakker en sekk med brødskiver, kaffe og en ekstra genser. Etter to timer tar de en pause ved et lite vann, og Erik leser en bok mens Luna svømmer.',
     '["Hvem skal Erik på tur med?", "Hva pakker Erik i sekken?", "Hva gjør Erik ved vannet?"]'::jsonb,
     NULL, 120,
     '#E85243', NULL, '#000000', '#FFFFFF'),
    (3, 'OPEN_RESPONSE_200_WORDS', 'Free Speech: My Ordinary Day',
     'Fortell om din vanlige dag. Hva gjør du om morgenen, på jobb eller skole, og på kvelden? Hva liker du best å gjøre i fritiden, og hvorfor? Svar med omtrent 200 ord.',
     NULL, 200, 150,
     '#D9D9D9', NULL, '#000000', '#000000')
ON CONFLICT (id) DO UPDATE SET
    updated_at = CASE
        WHEN (speaking_test_materials.test_type, speaking_test_materials.title, speaking_test_materials.prompt_text,
              speaking_test_materials.questions_json, speaking_test_materials.expected_word_count,
              speaking_test_materials.baseline_completion_seconds, speaking_test_materials.card_background_color,
              speaking_test_materials.card_background_image_url, speaking_test_materials.card_margin_color,
              speaking_test_materials.card_title_color)
             IS DISTINCT FROM
             (EXCLUDED.test_type, EXCLUDED.title, EXCLUDED.prompt_text, EXCLUDED.questions_json,
              EXCLUDED.expected_word_count, EXCLUDED.baseline_completion_seconds, EXCLUDED.card_background_color,
              EXCLUDED.card_background_image_url, EXCLUDED.card_margin_color, EXCLUDED.card_title_color)
        THEN now()
        ELSE speaking_test_materials.updated_at
    END,
    test_type = EXCLUDED.test_type,
    title = EXCLUDED.title,
    prompt_text = EXCLUDED.prompt_text,
    questions_json = EXCLUDED.questions_json,
    expected_word_count = EXCLUDED.expected_word_count,
    baseline_completion_seconds = EXCLUDED.baseline_completion_seconds,
    card_background_color = EXCLUDED.card_background_color,
    card_background_image_url = EXCLUDED.card_background_image_url,
    card_margin_color = EXCLUDED.card_margin_color,
    card_title_color = EXCLUDED.card_title_color;

-- Localized title and instructions (ADR0002). updated_at only moves when a value changes, so the app
-- re-syncs exactly when a translation was edited.
INSERT INTO speaking_test_material_translations (material_id, language_code, title, instructions)
VALUES
    (1, 'en', 'Read Aloud: An Ordinary Day', 'Read the text below aloud.'),
    (1, 'nb', 'Les høyt: En vanlig dag', 'Les teksten under høyt.'),
    (2, 'en', 'Comprehension: A Walk in the Forest', 'Read the text, then answer the three questions.'),
    (2, 'nb', 'Forståelse: Tur i skogen', 'Les teksten, og svar på de tre spørsmålene.'),
    (3, 'en', 'Free Speech: My Ordinary Day', 'Speak about the topic in about 200 words.'),
    (3, 'nb', 'Fri tale: Min vanlige dag', 'Snakk om temaet med omtrent 200 ord.')
ON CONFLICT (material_id, language_code) DO UPDATE SET
    updated_at = CASE
        WHEN (speaking_test_material_translations.title, speaking_test_material_translations.instructions)
             IS DISTINCT FROM (EXCLUDED.title, EXCLUDED.instructions)
        THEN now()
        ELSE speaking_test_material_translations.updated_at
    END,
    title = EXCLUDED.title,
    instructions = EXCLUDED.instructions;

-- Explicit ids above bypass the sequences, so move them past the seeded rows.
SELECT setval(pg_get_serial_sequence('users', 'id'), (SELECT MAX(id) FROM users));
SELECT setval(pg_get_serial_sequence('speaking_test_materials', 'id'), (SELECT MAX(id) FROM speaking_test_materials));
