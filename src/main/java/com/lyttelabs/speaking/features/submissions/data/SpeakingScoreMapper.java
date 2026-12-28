package com.lyttelabs.speaking.features.submissions.data;

import com.lyttelabs.speaking.features.submissions.domain.SpeakingScore;
import java.math.BigDecimal;
import java.math.RoundingMode;
import org.springframework.stereotype.Component;

@Component
public class SpeakingScoreMapper {

    private static final int PERCENTAGE_SCALE = 2;

    public SpeakingScore toDomain(SpeakingTestScoreEntity entity) {
        return new SpeakingScore(
                entity.getUserId(),
                entity.getTestMaterialId(),
                entity.getTestType(),
                entity.getAccuracyPercentage().doubleValue(),
                entity.getGrammarPercentage().doubleValue(),
                entity.getCompletionTimeSeconds(),
                entity.getAttemptCount(),
                entity.getUpdatedAt());
    }

    /** Copies the domain score onto the entity (new or existing). */
    public void applyTo(SpeakingTestScoreEntity entity, SpeakingScore score) {
        entity.applyScore(
                score.testType(),
                toDecimal(score.accuracyPercentage()),
                toDecimal(score.grammarPercentage()),
                score.completionTimeSeconds(),
                score.attemptCount(),
                score.updatedAt());
    }

    private BigDecimal toDecimal(double percentage) {
        return BigDecimal.valueOf(percentage).setScale(PERCENTAGE_SCALE, RoundingMode.HALF_UP);
    }
}
