package com.lyttelabs.speaking.shared.domain;

import java.time.LocalDate;
import java.util.Set;

/** Daily attendance log behind the Consistency % metric. */
public interface DailyActivityRepository {

    /** Counts one more completed test for the user on that day (creates the day's row if needed). */
    void recordTestCompleted(long userId, LocalDate date);

    /** Days within [from, to] (inclusive) on which the user completed at least one test. */
    Set<LocalDate> findActiveDates(long userId, LocalDate from, LocalDate to);
}
