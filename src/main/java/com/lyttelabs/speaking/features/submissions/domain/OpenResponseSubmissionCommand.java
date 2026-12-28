package com.lyttelabs.speaking.features.submissions.domain;

/** Submission for the 200-word open response; the transcript is evaluated on the backend. */
public record OpenResponseSubmissionCommand(
        Long userId,
        long testId,
        String transcript,
        int completionTimeSeconds) {
}
