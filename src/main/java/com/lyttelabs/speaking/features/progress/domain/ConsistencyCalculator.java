package com.lyttelabs.speaking.features.progress.domain;

import com.lyttelabs.speaking.shared.domain.Percentages;
import java.time.LocalDate;
import java.util.Set;

/** Consistency = share of the last N days (ending today) on which the learner took a test. */
public final class ConsistencyCalculator {

    private ConsistencyCalculator() {
    }

    /** First day of the window, so callers can query exactly the days that count. */
    public static LocalDate windowStart(LocalDate today, int windowDays) {
        return today.minusDays(windowDays - 1L);
    }

    public static double calculate(Set<LocalDate> activeDates, LocalDate today, int windowDays) {
        LocalDate start = windowStart(today, windowDays);
        long activeDaysInWindow = activeDates.stream()
                .filter(date -> !date.isBefore(start) && !date.isAfter(today))
                .count();
        return Percentages.ratioPercentage(activeDaysInWindow, windowDays);
    }
}
