package com.lyttelabs.speaking.features.submissions.domain;

import com.lyttelabs.speaking.features.testmaterials.domain.TestMaterial;
import com.lyttelabs.speaking.shared.domain.DailyActivityRepository;
import com.lyttelabs.speaking.shared.domain.Percentages;
import java.time.Clock;
import java.time.LocalDate;
import java.time.LocalDateTime;
import org.springframework.stereotype.Service;

/**
 * Stores a scored attempt: overrides the user's previous score for the material and logs
 * today's activity. Shared by both submission use cases (DRY). Must run inside the caller's
 * transaction so the score and the activity log change together.
 */
@Service
public class SubmissionRecorder {

    private static final int FIRST_ATTEMPT = 1;

    private final SpeakingScoreRepository scoreRepository;
    private final DailyActivityRepository activityRepository;
    private final Clock clock;

    public SubmissionRecorder(SpeakingScoreRepository scoreRepository,
                              DailyActivityRepository activityRepository,
                              Clock clock) {
        this.scoreRepository = scoreRepository;
        this.activityRepository = activityRepository;
        this.clock = clock;
    }

    public SubmissionResult record(long userId, TestMaterial material,
                                   double accuracy, double grammar, int completionTimeSeconds) {
        double roundedAccuracy = Percentages.round(Percentages.clamp(accuracy));
        double roundedGrammar = Percentages.round(Percentages.clamp(grammar));

        var previous = scoreRepository.find(userId, material.id());
        int attemptCount = previous.map(score -> score.attemptCount() + 1).orElse(FIRST_ATTEMPT);

        scoreRepository.save(new SpeakingScore(
                userId, material.id(), material.testType(),
                roundedAccuracy, roundedGrammar, completionTimeSeconds,
                attemptCount, LocalDateTime.now(clock)));
        activityRepository.recordTestCompleted(userId, LocalDate.now(clock));

        return new SubmissionResult(
                material.id(), material.testType(),
                roundedAccuracy, roundedGrammar, completionTimeSeconds,
                previous.isPresent());
    }
}
