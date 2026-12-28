package com.lyttelabs.speaking.features.progress.domain;

/** Averages over the attempted materials, plus the daily-attendance consistency. */
public record OverallMetrics(
        double overallAccuracyPercentage,
        double overallGrammarPercentage,
        double overallCompletionTimePercentage,
        double consistencyPercentage) {
}
