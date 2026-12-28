package com.lyttelabs.speaking.features.submissions.data;

import com.lyttelabs.speaking.features.submissions.domain.SpeakingScore;
import com.lyttelabs.speaking.features.submissions.domain.SpeakingScoreRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Repository;

@Repository
public class SpeakingScoreRepositoryImpl implements SpeakingScoreRepository {

    private final SpeakingTestScoreJpaRepository jpaRepository;
    private final SpeakingScoreMapper mapper;

    public SpeakingScoreRepositoryImpl(SpeakingTestScoreJpaRepository jpaRepository, SpeakingScoreMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public Optional<SpeakingScore> find(long userId, long testMaterialId) {
        return jpaRepository.findByUserIdAndTestMaterialId(userId, testMaterialId).map(mapper::toDomain);
    }

    @Override
    public List<SpeakingScore> findAllByUser(long userId) {
        return jpaRepository.findAllByUserId(userId).stream().map(mapper::toDomain).toList();
    }

    @Override
    public SpeakingScore save(SpeakingScore score) {
        SpeakingTestScoreEntity entity = jpaRepository
                .findByUserIdAndTestMaterialId(score.userId(), score.testMaterialId())
                .orElseGet(() -> new SpeakingTestScoreEntity(score.userId(), score.testMaterialId()));
        mapper.applyTo(entity, score);
        return mapper.toDomain(jpaRepository.save(entity));
    }
}
