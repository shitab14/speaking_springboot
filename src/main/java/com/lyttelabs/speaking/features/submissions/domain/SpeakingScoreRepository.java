package com.lyttelabs.speaking.features.submissions.domain;

import java.util.List;
import java.util.Optional;

public interface SpeakingScoreRepository {

    Optional<SpeakingScore> find(long userId, long testMaterialId);

    List<SpeakingScore> findAllByUser(long userId);

    /** Inserts the score, or overrides the user's existing score for the same material. */
    SpeakingScore save(SpeakingScore score);
}
