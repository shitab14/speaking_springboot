package com.lyttelabs.speaking.features.submissions.presentation;

import com.lyttelabs.speaking.features.submissions.domain.StandardSubmissionCommand;
import com.lyttelabs.speaking.features.testmaterials.domain.TestType;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

/** Body of POST /submissions/standard (READ_ALOUD and COMPREHENSION). */
public record StandardSubmissionRequest(
        Long userId,
        @NotNull Long testId,
        @NotNull TestType testType,
        @NotNull @DecimalMin("0.0") @DecimalMax("100.0") Double scorePercentage,
        @NotNull @PositiveOrZero Integer completionTimeSeconds) {

    public StandardSubmissionCommand toCommand() {
        return new StandardSubmissionCommand(userId, testId, testType, scorePercentage, completionTimeSeconds);
    }
}
