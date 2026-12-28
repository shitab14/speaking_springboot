package com.lyttelabs.speaking.features.testmaterials.data;

import com.lyttelabs.speaking.features.testmaterials.domain.TestType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import java.util.List;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

/** Read-only mapping of seeded test materials (the demo has no endpoint that creates them). */
@Entity
@Table(name = "speaking_test_materials")
public class TestMaterialEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "test_type", nullable = false)
    private TestType testType;

    @Column(nullable = false)
    private String title;

    @Column(name = "prompt_text", nullable = false, columnDefinition = "TEXT")
    private String promptText;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "questions_json", columnDefinition = "jsonb")
    private List<String> questions;

    @Column(name = "expected_word_count")
    private Integer expectedWordCount;

    @Column(name = "baseline_completion_seconds", nullable = false)
    private int baselineCompletionSeconds;

    /** Set by the database (default now() / seed upsert); never written by the app. */
    @Column(name = "updated_at", insertable = false, updatable = false)
    private LocalDateTime updatedAt;

    @Column(name = "card_background_color", nullable = false)
    private String cardBackgroundColor;

    @Column(name = "card_background_image_url", columnDefinition = "TEXT")
    private String cardBackgroundImageUrl;

    @Column(name = "card_margin_color", nullable = false)
    private String cardMarginColor;

    @Column(name = "card_title_color", nullable = false)
    private String cardTitleColor;

    protected TestMaterialEntity() {
        // required by JPA
    }

    public Long getId() {
        return id;
    }

    public TestType getTestType() {
        return testType;
    }

    public String getTitle() {
        return title;
    }

    public String getPromptText() {
        return promptText;
    }

    public List<String> getQuestions() {
        return questions;
    }

    public Integer getExpectedWordCount() {
        return expectedWordCount;
    }

    public int getBaselineCompletionSeconds() {
        return baselineCompletionSeconds;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public String getCardBackgroundColor() {
        return cardBackgroundColor;
    }

    public String getCardBackgroundImageUrl() {
        return cardBackgroundImageUrl;
    }

    public String getCardMarginColor() {
        return cardMarginColor;
    }

    public String getCardTitleColor() {
        return cardTitleColor;
    }
}
