package com.lyttelabs.speaking.features.testmaterials.domain;

import com.lyttelabs.speaking.shared.domain.Language;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface TestMaterialRepository {

    /** All materials ordered by id, with title and instructions in [language] (English when missing). */
    List<TestMaterial> findAll(Language language);

    /** One material in English (used where the localized text is not needed). */
    Optional<TestMaterial> findById(long id);

    /** Latest change over all materials and their translations; empty when there are no materials. */
    Optional<LocalDateTime> findLastUpdatedAt();
}
