package com.lyttelabs.speaking.features.progress.domain;

import com.lyttelabs.speaking.shared.domain.Percentages;

/** Turns a completion time into a % of the material's baseline time. */
public final class CompletionTimeCalculator {

    private static final double FULL_MARKS = 100.0;

    private CompletionTimeCalculator() {
    }

    /**
     * 100% means the learner finished within the baseline time; slower attempts score lower
     * (e.g. twice the baseline = 50%). Capped at 100% so a very fast time cannot hide weak scores.
     */
    public static double percentageAgainstBaseline(int baselineSeconds, int actualSeconds) {
        if (actualSeconds <= 0) {
            return FULL_MARKS;
        }
        return Percentages.ratioPercentage(baselineSeconds, actualSeconds);
    }
}
