package com.lyttelabs.speaking.features.testmaterials.domain;

import java.time.LocalDateTime;
import java.util.Optional;
import org.springframework.stereotype.Service;

/** Cheap "version" of the materials: the app compares it to decide whether to re-download. */
@Service
public class GetMaterialsLastUpdatedUseCase {

    private final TestMaterialRepository repository;

    public GetMaterialsLastUpdatedUseCase(TestMaterialRepository repository) {
        this.repository = repository;
    }

    public Optional<LocalDateTime> execute() {
        return repository.findLastUpdatedAt();
    }
}
