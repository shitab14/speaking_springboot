package com.lyttelabs.speaking.features.submissions.domain;

import com.lyttelabs.speaking.features.testmaterials.domain.TestType;

public record SubmissionResult(
        long testId,
        TestType testType,
        double accuracyPercentage,
        double grammarPercentage,
        int completionTimeSeconds,
        boolean overriddenPreviousScore) {
}
