package com.lyttelabs.speaking.features.testmaterials.presentation;

import com.lyttelabs.speaking.features.testmaterials.domain.GetTestMaterialsUseCase;
import com.lyttelabs.speaking.shared.domain.Language;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/speaking")
public class SpeakingMaterialsController {

    private final GetTestMaterialsUseCase getTestMaterials;

    public SpeakingMaterialsController(GetTestMaterialsUseCase getTestMaterials) {
        this.getTestMaterials = getTestMaterials;
    }

    @GetMapping("/materials")
    public List<TestMaterialResponse> getMaterials(Language language) {
        return getTestMaterials.execute(language).stream().map(TestMaterialResponse::from).toList();
    }
}
