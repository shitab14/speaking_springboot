package com.lyttelabs.speaking.features.submissions.presentation;

import com.lyttelabs.speaking.features.submissions.domain.SubmissionResult;
import com.lyttelabs.speaking.features.testmaterials.domain.TestType;

public record SubmissionResponse(
        long testId,
        TestType testType,
        double accuracyPercentage,
        double grammarPercentage,
        int completionTimeSeconds,
        boolean overriddenPreviousScore) {

    public static SubmissionResponse from(SubmissionResult result) {
        return new SubmissionResponse(
                result.testId(),
                result.testType(),
                result.accuracyPercentage(),
                result.grammarPercentage(),
                result.completionTimeSeconds(),
                result.overriddenPreviousScore());
    }
}
