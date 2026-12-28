package com.lyttelabs.speaking.features.testmaterials.data;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

/** Read-only mapping of the localized title and instructions of a material. */
@Entity
@Table(name = "speaking_test_material_translations")
public class TestMaterialTranslationEntity {

    @EmbeddedId
    private TestMaterialTranslationId id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String instructions;

    /** Set by the database (default now() / seed upsert); never written by the app. */
    @Column(name = "updated_at", insertable = false, updatable = false)
    private LocalDateTime updatedAt;

    protected TestMaterialTranslationEntity() {
        // required by JPA
    }

    public TestMaterialTranslationId getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getInstructions() {
        return instructions;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}
