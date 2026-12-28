package com.lyttelabs.speaking.features.submissions.data;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpeakingTestScoreJpaRepository extends JpaRepository<SpeakingTestScoreEntity, Long> {

    Optional<SpeakingTestScoreEntity> findByUserIdAndTestMaterialId(Long userId, Long testMaterialId);

    List<SpeakingTestScoreEntity> findAllByUserId(Long userId);
}
