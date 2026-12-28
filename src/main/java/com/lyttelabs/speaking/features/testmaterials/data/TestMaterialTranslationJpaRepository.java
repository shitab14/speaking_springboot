package com.lyttelabs.speaking.features.testmaterials.data;

import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface TestMaterialTranslationJpaRepository
        extends JpaRepository<TestMaterialTranslationEntity, TestMaterialTranslationId> {

    @Query("select t from TestMaterialTranslationEntity t where t.id.languageCode = :languageCode")
    List<TestMaterialTranslationEntity> findByLanguageCode(String languageCode);

    /** Null when there are no translations. */
    @Query("select max(t.updatedAt) from TestMaterialTranslationEntity t")
    LocalDateTime findMaxUpdatedAt();
}
