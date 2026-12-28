package com.lyttelabs.speaking.features.testmaterials.data;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

/** Composite key of a translation row: one row per material and language. */
@Embeddable
public record TestMaterialTranslationId(
        @Column(name = "material_id") Long materialId,
        @Column(name = "language_code") String languageCode) {
}
