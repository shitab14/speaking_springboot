package com.lyttelabs.speaking.features.testmaterials.domain;

import com.lyttelabs.speaking.shared.domain.Language;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class GetTestMaterialsUseCase {

    private final TestMaterialRepository repository;

    public GetTestMaterialsUseCase(TestMaterialRepository repository) {
        this.repository = repository;
    }

    public List<TestMaterial> execute(Language language) {
        return repository.findAll(language);
    }
}
