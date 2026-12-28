package com.lyttelabs.speaking.shared.data;

import com.lyttelabs.speaking.shared.domain.DailyActivityRepository;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;
import org.springframework.stereotype.Repository;

@Repository
public class DailyActivityRepositoryImpl implements DailyActivityRepository {

    private final DailyActivityJpaRepository jpaRepository;

    public DailyActivityRepositoryImpl(DailyActivityJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public void recordTestCompleted(long userId, LocalDate date) {
        jpaRepository.incrementTestsCompleted(userId, date);
    }

    @Override
    public Set<LocalDate> findActiveDates(long userId, LocalDate from, LocalDate to) {
        return new HashSet<>(jpaRepository.findActivityDates(userId, from, to));
    }
}
