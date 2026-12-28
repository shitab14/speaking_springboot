package com.lyttelabs.speaking.features.testmaterials.domain;

import java.time.LocalDateTime;
import java.util.List;

/**
 * A Speaking test the learner can take.
 *
 * @param title                     localized for the requested language (English by default)
 * @param instructions              localized short task sentence, e.g. "Read the text below aloud."
 * @param promptText                the Norwegian learning content (not localized)
 * @param questions                 the comprehension questions; empty for other test types
 * @param expectedWordCount         target spoken length (open response only), otherwise null
 * @param baselineCompletionSeconds reference time used to compute the Completion Time %
 * @param updatedAt                 when the material (content or card style) last changed
 * @param card                      how the mobile app styles this material's card
 */
public record TestMaterial(
        long id,
        TestType testType,
        String title,
        String instructions,
        String promptText,
        List<String> questions,
        Integer expectedWordCount,
        int baselineCompletionSeconds,
        LocalDateTime updatedAt,
        CardStyle card) {
}
