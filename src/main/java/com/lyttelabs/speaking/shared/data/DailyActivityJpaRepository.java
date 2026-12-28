package com.lyttelabs.speaking.shared.data;

import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface DailyActivityJpaRepository extends JpaRepository<DailyActivityLogEntity, Long> {

    /** Single atomic statement, so two quick submissions cannot race on the (user, date) row. */
    @Modifying
    @Query(value = """
            INSERT INTO daily_activity_logs (user_id, activity_date, tests_completed_count)
            VALUES (:userId, :activityDate, 1)
            ON CONFLICT (user_id, activity_date)
            DO UPDATE SET tests_completed_count = daily_activity_logs.tests_completed_count + 1
            """, nativeQuery = true)
    void incrementTestsCompleted(@Param("userId") long userId, @Param("activityDate") LocalDate activityDate);

    @Query("""
            select e.activityDate from DailyActivityLogEntity e
            where e.userId = :userId and e.activityDate between :startDate and :endDate
            """)
    List<LocalDate> findActivityDates(@Param("userId") long userId,
                                      @Param("startDate") LocalDate startDate,
                                      @Param("endDate") LocalDate endDate);
}
