package com.lyttelabs.speaking.features.submissions.data;

import com.lyttelabs.speaking.features.testmaterials.domain.TestType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "speaking_test_scores")
public class SpeakingTestScoreEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "test_material_id", nullable = false)
    private Long testMaterialId;

    @Enumerated(EnumType.STRING)
    @Column(name = "test_type", nullable = false)
    private TestType testType;

    @Column(name = "accuracy_percentage", nullable = false, precision = 5, scale = 2)
    private BigDecimal accuracyPercentage;

    @Column(name = "grammar_percentage", nullable = false, precision = 5, scale = 2)
    private BigDecimal grammarPercentage;

    @Column(name = "completion_time_seconds", nullable = false)
    private int completionTimeSeconds;

    @Column(name = "attempt_count", nullable = false)
    private int attemptCount;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    protected SpeakingTestScoreEntity() {
        // required by JPA
    }

    public SpeakingTestScoreEntity(Long userId, Long testMaterialId) {
        this.userId = userId;
        this.testMaterialId = testMaterialId;
    }

    /** Overwrites every scored field; used for both the first save and a re-attempt. */
    public void applyScore(TestType testType, BigDecimal accuracyPercentage, BigDecimal grammarPercentage,
                           int completionTimeSeconds, int attemptCount, LocalDateTime updatedAt) {
        this.testType = testType;
        this.accuracyPercentage = accuracyPercentage;
        this.grammarPercentage = grammarPercentage;
        this.completionTimeSeconds = completionTimeSeconds;
        this.attemptCount = attemptCount;
        this.updatedAt = updatedAt;
    }

    public Long getUserId() {
        return userId;
    }

    public Long getTestMaterialId() {
        return testMaterialId;
    }

    public TestType getTestType() {
        return testType;
    }

    public BigDecimal getAccuracyPercentage() {
        return accuracyPercentage;
    }

    public BigDecimal getGrammarPercentage() {
        return grammarPercentage;
    }

    public int getCompletionTimeSeconds() {
        return completionTimeSeconds;
    }

    public int getAttemptCount() {
        return attemptCount;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}
