package com.lyttelabs.speaking.features.testmaterials.data;

import com.lyttelabs.speaking.features.testmaterials.domain.CardStyle;
import com.lyttelabs.speaking.features.testmaterials.domain.TestMaterial;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class TestMaterialMapper {

    /**
     * Maps a material using [translation] for title and instructions; a missing translation falls back to the
     * English title stored on the material and an empty instruction.
     */
    public TestMaterial toDomain(TestMaterialEntity entity, TestMaterialTranslationEntity translation) {
        List<String> questions = entity.getQuestions() != null ? entity.getQuestions() : List.of();
        CardStyle card = new CardStyle(
                entity.getCardBackgroundColor(),
                entity.getCardBackgroundImageUrl(),
                entity.getCardMarginColor(),
                entity.getCardTitleColor());
        return new TestMaterial(
                entity.getId(),
                entity.getTestType(),
                translation != null ? translation.getTitle() : entity.getTitle(),
                translation != null ? translation.getInstructions() : "",
                entity.getPromptText(),
                questions,
                entity.getExpectedWordCount(),
                entity.getBaselineCompletionSeconds(),
                entity.getUpdatedAt(),
                card);
    }
}
