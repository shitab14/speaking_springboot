package com.lyttelabs.speaking.features.testmaterials.presentation;

import com.lyttelabs.speaking.features.testmaterials.domain.CardStyle;
import com.lyttelabs.speaking.features.testmaterials.domain.TestMaterial;
import com.lyttelabs.speaking.features.testmaterials.domain.TestType;
import java.time.LocalDateTime;
import java.util.List;

public record TestMaterialResponse(
        long id,
        TestType testType,
        String title,
        String instructions,
        String promptText,
        List<String> questions,
        Integer expectedWordCount,
        int baselineCompletionSeconds,
        LocalDateTime updatedAt,
        CardResponse card) {

    public static TestMaterialResponse from(TestMaterial material) {
        return new TestMaterialResponse(
                material.id(),
                material.testType(),
                material.title(),
                material.instructions(),
                material.promptText(),
                material.questions(),
                material.expectedWordCount(),
                material.baselineCompletionSeconds(),
                material.updatedAt(),
                CardResponse.from(material.card()));
    }

    /** Card styling for the mobile app; colors are "#RRGGBB". */
    public record CardResponse(
            String backgroundColor,
            String backgroundImageUrl,
            String marginColor,
            String titleColor) {

        static CardResponse from(CardStyle card) {
            return new CardResponse(
                    card.backgroundColor(),
                    card.backgroundImageUrl(),
                    card.marginColor(),
                    card.titleColor());
        }
    }
}
