package com.lyttelabs.speaking.features.progress.domain;

import com.lyttelabs.speaking.features.submissions.domain.SpeakingScore;
import com.lyttelabs.speaking.features.submissions.domain.SpeakingScoreRepository;
import com.lyttelabs.speaking.features.testmaterials.domain.TestMaterial;
import com.lyttelabs.speaking.features.testmaterials.domain.TestMaterialRepository;
import com.lyttelabs.speaking.shared.config.SpeakingProperties;
import com.lyttelabs.speaking.shared.domain.DailyActivityRepository;
import com.lyttelabs.speaking.shared.domain.Language;
import com.lyttelabs.speaking.shared.domain.Percentages;
import com.lyttelabs.speaking.shared.domain.UserResolver;
import java.time.Clock;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Builds the per-material progress and the overall metrics for one user. */
@Service
@Transactional(readOnly = true)
public class GetUserProgressUseCase {

    private final UserResolver userResolver;
    private final TestMaterialRepository materialRepository;
    private final SpeakingScoreRepository scoreRepository;
    private final DailyActivityRepository activityRepository;
    private final SpeakingProperties properties;
    private final Clock clock;

    public GetUserProgressUseCase(UserResolver userResolver,
                                  TestMaterialRepository materialRepository,
                                  SpeakingScoreRepository scoreRepository,
                                  DailyActivityRepository activityRepository,
                                  SpeakingProperties properties,
                                  Clock clock) {
        this.userResolver = userResolver;
        this.materialRepository = materialRepository;
        this.scoreRepository = scoreRepository;
        this.activityRepository = activityRepository;
        this.properties = properties;
        this.clock = clock;
    }

    public UserProgress execute(Long requestedUserId, Language language) {
        long userId = userResolver.resolve(requestedUserId);
        List<TestMaterial> materials = materialRepository.findAll(language);
        Map<Long, SpeakingScore> scoresByMaterial = scoreRepository.findAllByUser(userId).stream()
                .collect(Collectors.toMap(SpeakingScore::testMaterialId, Function.identity()));

        List<MaterialProgress> materialsProgress = materials.stream()
                .map(material -> toMaterialProgress(material, scoresByMaterial.get(material.id())))
                .toList();
        return new UserProgress(materialsProgress, calculateOverall(userId, materialsProgress));
    }

    private MaterialProgress toMaterialProgress(TestMaterial material, SpeakingScore score) {
        if (score == null) {
            return new MaterialProgress(material.id(), material.testType(), material.title(),
                    ProgressStatus.NOT_STARTED, null, null, null, null, 0, null);
        }
        double completionTimePercentage = CompletionTimeCalculator.percentageAgainstBaseline(
                material.baselineCompletionSeconds(), score.completionTimeSeconds());
        return new MaterialProgress(material.id(), material.testType(), material.title(),
                ProgressStatus.COMPLETED,
                score.accuracyPercentage(), score.grammarPercentage(),
                score.completionTimeSeconds(), Percentages.round(completionTimePercentage),
                score.attemptCount(), score.updatedAt());
    }

    private OverallMetrics calculateOverall(long userId, List<MaterialProgress> materialsProgress) {
        List<MaterialProgress> attempted = materialsProgress.stream()
                .filter(progress -> progress.status() == ProgressStatus.COMPLETED)
                .toList();

        return new OverallMetrics(
                averageOf(attempted, MaterialProgress::accuracyPercentage),
                averageOf(attempted, MaterialProgress::grammarPercentage),
                averageOf(attempted, MaterialProgress::completionTimePercentage),
                calculateConsistency(userId));
    }

    private double averageOf(List<MaterialProgress> attempted, Function<MaterialProgress, Double> metric) {
        return Percentages.round(Percentages.average(attempted.stream().map(metric).toList()));
    }

    private double calculateConsistency(long userId) {
        LocalDate today = LocalDate.now(clock);
        int windowDays = properties.consistencyWindowDays();
        LocalDate windowStart = ConsistencyCalculator.windowStart(today, windowDays);
        var activeDates = activityRepository.findActiveDates(userId, windowStart, today);
        return Percentages.round(ConsistencyCalculator.calculate(activeDates, today, windowDays));
    }
}
