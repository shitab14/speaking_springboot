package com.lyttelabs.speaking.features.submissions.domain;

import com.lyttelabs.speaking.features.testmaterials.domain.TestType;
import java.time.LocalDateTime;

/** The latest score a user holds for one test material. */
public record SpeakingScore(
        long userId,
        long testMaterialId,
        TestType testType,
        double accuracyPercentage,
        double grammarPercentage,
        int completionTimeSeconds,
        int attemptCount,
        LocalDateTime updatedAt) {
}
