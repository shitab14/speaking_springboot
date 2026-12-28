package com.lyttelabs.speaking.shared.domain;

import java.util.Collection;

/** Shared percentage maths (DRY): keeps every score on the same 0-100 scale and rounding. */
public final class Percentages {

    private static final double MIN_PERCENTAGE = 0.0;
    private static final double MAX_PERCENTAGE = 100.0;
    private static final double ROUNDING_FACTOR = 100.0; // two decimals

    private Percentages() {
    }

    public static double clamp(double value) {
        return Math.max(MIN_PERCENTAGE, Math.min(MAX_PERCENTAGE, value));
    }

    /** {@code part / whole} as a 0-100 percentage; 0 when {@code whole} is not positive. */
    public static double ratioPercentage(double part, double whole) {
        if (whole <= 0) {
            return MIN_PERCENTAGE;
        }
        return clamp(part / whole * MAX_PERCENTAGE);
    }

    /** Average of the values, or 0 when there are none. */
    public static double average(Collection<Double> values) {
        return values.stream().mapToDouble(Double::doubleValue).average().orElse(0.0);
    }

    public static double round(double value) {
        return Math.round(value * ROUNDING_FACTOR) / ROUNDING_FACTOR;
    }
}
