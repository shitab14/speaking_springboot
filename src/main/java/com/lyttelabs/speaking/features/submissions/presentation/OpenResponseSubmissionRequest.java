package com.lyttelabs.speaking.features.submissions.presentation;

import com.lyttelabs.speaking.features.submissions.domain.OpenResponseSubmissionCommand;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

/** Body of POST /submissions/open-response (200-word spoken answer, already transcribed). */
public record OpenResponseSubmissionRequest(
        Long userId,
        @NotNull Long testId,
        @NotBlank @Size(max = 10000) String transcript,
        @NotNull @PositiveOrZero Integer completionTimeSeconds) {

    public OpenResponseSubmissionCommand toCommand() {
        return new OpenResponseSubmissionCommand(userId, testId, transcript, completionTimeSeconds);
    }
}
