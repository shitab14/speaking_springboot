package com.lyttelabs.speaking.shared.data;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;

/** Read-side mapping; rows are written by the atomic upsert in {@link DailyActivityJpaRepository}. */
@Entity
@Table(name = "daily_activity_logs")
public class DailyActivityLogEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "activity_date", nullable = false)
    private LocalDate activityDate;

    @Column(name = "tests_completed_count", nullable = false)
    private int testsCompletedCount;

    protected DailyActivityLogEntity() {
        // required by JPA
    }

    public Long getId() {
        return id;
    }

    public Long getUserId() {
        return userId;
    }

    public LocalDate getActivityDate() {
        return activityDate;
    }

    public int getTestsCompletedCount() {
        return testsCompletedCount;
    }
}
