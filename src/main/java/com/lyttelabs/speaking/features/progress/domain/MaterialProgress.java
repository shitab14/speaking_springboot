package com.lyttelabs.speaking.features.progress.domain;

import com.lyttelabs.speaking.features.testmaterials.domain.TestType;
import java.time.LocalDateTime;

/**
 * Progress on one test material. The score fields are null until the first attempt.
 */
public record MaterialProgress(
        long materialId,
        TestType testType,
        String title,
        ProgressStatus status,
        Double accuracyPercentage,
        Double grammarPercentage,
        Integer completionTimeSeconds,
        Double completionTimePercentage,
        int attemptCount,
        LocalDateTime lastAttemptedAt) {
}
