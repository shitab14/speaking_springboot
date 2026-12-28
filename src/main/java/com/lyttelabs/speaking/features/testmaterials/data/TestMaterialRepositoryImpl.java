package com.lyttelabs.speaking.features.testmaterials.data;

import com.lyttelabs.speaking.features.testmaterials.domain.TestMaterial;
import com.lyttelabs.speaking.features.testmaterials.domain.TestMaterialRepository;
import com.lyttelabs.speaking.shared.domain.Language;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Stream;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
@Transactional(readOnly = true)
public class TestMaterialRepositoryImpl implements TestMaterialRepository {

    private final TestMaterialJpaRepository jpaRepository;
    private final TestMaterialTranslationJpaRepository translationRepository;
    private final TestMaterialMapper mapper;

    public TestMaterialRepositoryImpl(TestMaterialJpaRepository jpaRepository,
                                      TestMaterialTranslationJpaRepository translationRepository,
                                      TestMaterialMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.translationRepository = translationRepository;
        this.mapper = mapper;
    }

    @Override
    public List<TestMaterial> findAll(Language language) {
        Map<Long, TestMaterialTranslationEntity> translations = translationsByMaterial(language);
        return jpaRepository.findAll(Sort.by("id")).stream()
                .map(entity -> mapper.toDomain(entity, translations.get(entity.getId())))
                .toList();
    }

    @Override
    public Optional<TestMaterial> findById(long id) {
        Map<Long, TestMaterialTranslationEntity> translations = translationsByMaterial(Language.DEFAULT);
        return jpaRepository.findById(id).map(entity -> mapper.toDomain(entity, translations.get(entity.getId())));
    }

    @Override
    public Optional<LocalDateTime> findLastUpdatedAt() {
        return Stream.of(jpaRepository.findMaxUpdatedAt(), translationRepository.findMaxUpdatedAt())
                .filter(timestamp -> timestamp != null)
                .max(LocalDateTime::compareTo);
    }

    /** Translations in [language]; English fills any material that has none in that language. */
    private Map<Long, TestMaterialTranslationEntity> translationsByMaterial(Language language) {
        Map<Long, TestMaterialTranslationEntity> result = new HashMap<>();
        translationRepository.findByLanguageCode(Language.DEFAULT.code())
                .forEach(t -> result.put(t.getId().materialId(), t));
        if (language != Language.DEFAULT) {
            translationRepository.findByLanguageCode(language.code())
                    .forEach(t -> result.put(t.getId().materialId(), t));
        }
        return result;
    }
}
