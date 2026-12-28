package com.lyttelabs.speaking.features.submissions.domain;

import com.lyttelabs.speaking.features.testmaterials.domain.TestType;

/** Submission for READ_ALOUD / COMPREHENSION; the score was computed on the frontend. */
public record StandardSubmissionCommand(
        Long userId,
        long testId,
        TestType testType,
        double scorePercentage,
        int completionTimeSeconds) {
}
