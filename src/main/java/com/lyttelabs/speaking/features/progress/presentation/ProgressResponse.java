package com.lyttelabs.speaking.features.progress.presentation;

import com.lyttelabs.speaking.features.progress.domain.MaterialProgress;
import com.lyttelabs.speaking.features.progress.domain.OverallMetrics;
import com.lyttelabs.speaking.features.progress.domain.ProgressStatus;
import com.lyttelabs.speaking.features.progress.domain.UserProgress;
import com.lyttelabs.speaking.features.testmaterials.domain.TestType;
import java.time.LocalDateTime;
import java.util.List;

public record ProgressResponse(List<MaterialProgressResponse> materialsProgress, OverallMetricsResponse overallMetrics) {

    public static ProgressResponse from(UserProgress progress) {
        return new ProgressResponse(
                progress.materialsProgress().stream().map(MaterialProgressResponse::from).toList(),
                OverallMetricsResponse.from(progress.overallMetrics()));
    }

    public record MaterialProgressResponse(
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

        static MaterialProgressResponse from(MaterialProgress progress) {
            return new MaterialProgressResponse(
                    progress.materialId(), progress.testType(), progress.title(), progress.status(),
                    progress.accuracyPercentage(), progress.grammarPercentage(),
                    progress.completionTimeSeconds(), progress.completionTimePercentage(),
                    progress.attemptCount(), progress.lastAttemptedAt());
        }
    }

    public record OverallMetricsResponse(
            double overallAccuracyPercentage,
            double overallGrammarPercentage,
            double overallCompletionTimePercentage,
            double consistencyPercentage) {

        static OverallMetricsResponse from(OverallMetrics metrics) {
            return new OverallMetricsResponse(
                    metrics.overallAccuracyPercentage(), metrics.overallGrammarPercentage(),
                    metrics.overallCompletionTimePercentage(), metrics.consistencyPercentage());
        }
    }
}
