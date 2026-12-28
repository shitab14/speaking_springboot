package com.lyttelabs.speaking.features.submissions.network;

import com.lyttelabs.speaking.features.submissions.domain.EvaluationResult;
import com.lyttelabs.speaking.features.submissions.domain.OpenResponseEvaluator;
import com.lyttelabs.speaking.features.testmaterials.domain.TestMaterial;
import com.lyttelabs.speaking.shared.domain.Percentages;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.stream.Collectors;
import org.springframework.stereotype.Component;

/**
 * DEMO evaluator: a deterministic, offline stand-in for the AI / MCP evaluator.
 * It uses cheap text heuristics, not real Norwegian language understanding, and is meant
 * to be replaced by a real client implementing {@link OpenResponseEvaluator}.
 *
 * <ul>
 *   <li>Accuracy = 70% length (spoken words vs. expected) + 30% relevance (prompt keywords used).</li>
 *   <li>Grammar = average of sentence structure (sentences of a sensible length) and
 *       word usage (vocabulary variety).</li>
 * </ul>
 */
@Component
public class DummyOpenResponseEvaluator implements OpenResponseEvaluator {

    private static final int DEFAULT_EXPECTED_WORDS = 200;
    private static final double LENGTH_WEIGHT = 0.7;
    private static final double RELEVANCE_WEIGHT = 0.3;
    private static final int MIN_KEYWORD_LENGTH = 5;
    private static final int MIN_SENTENCE_WORDS = 3;
    private static final int MAX_SENTENCE_WORDS = 30;
    /** Share of distinct words in natural speech that counts as full marks for variety. */
    private static final double TARGET_VOCABULARY_VARIETY = 0.6;

    @Override
    public EvaluationResult evaluate(TestMaterial material, String transcript) {
        List<String> words = splitWords(transcript);
        if (words.isEmpty()) {
            return new EvaluationResult(0.0, 0.0);
        }
        return new EvaluationResult(
                Percentages.round(calculateAccuracy(material, words)),
                Percentages.round(calculateGrammar(transcript, words)));
    }

    private double calculateAccuracy(TestMaterial material, List<String> words) {
        int expectedWords = material.expectedWordCount() != null
                ? material.expectedWordCount() : DEFAULT_EXPECTED_WORDS;
        double lengthScore = Percentages.ratioPercentage(words.size(), expectedWords);
        double relevanceScore = calculateRelevance(material.promptText(), words);
        return LENGTH_WEIGHT * lengthScore + RELEVANCE_WEIGHT * relevanceScore;
    }

    /** Share of the prompt's longer words that the speaker also used. */
    private double calculateRelevance(String promptText, List<String> spokenWords) {
        Set<String> keywords = splitWords(promptText).stream()
                .filter(word -> word.length() >= MIN_KEYWORD_LENGTH)
                .collect(Collectors.toSet());
        if (keywords.isEmpty()) {
            return 0.0;
        }
        Set<String> spoken = Set.copyOf(spokenWords);
        long used = keywords.stream().filter(spoken::contains).count();
        return Percentages.ratioPercentage(used, keywords.size());
    }

    private double calculateGrammar(String transcript, List<String> words) {
        return (calculateSentenceStructure(transcript) + calculateWordUsage(words)) / 2.0;
    }

    /** Share of sentences whose length looks like a real sentence (not a fragment or a run-on). */
    private double calculateSentenceStructure(String transcript) {
        List<Integer> sentenceLengths = Arrays.stream(transcript.split("[.!?]+"))
                .map(sentence -> splitWords(sentence).size())
                .filter(length -> length > 0)
                .toList();
        if (sentenceLengths.isEmpty()) {
            return 0.0;
        }
        long wellFormed = sentenceLengths.stream()
                .filter(length -> length >= MIN_SENTENCE_WORDS && length <= MAX_SENTENCE_WORDS)
                .count();
        return Percentages.ratioPercentage(wellFormed, sentenceLengths.size());
    }

    private double calculateWordUsage(List<String> words) {
        double variety = (double) Set.copyOf(words).size() / words.size();
        return Percentages.ratioPercentage(variety, TARGET_VOCABULARY_VARIETY);
    }

    private List<String> splitWords(String text) {
        return Arrays.stream(text.toLowerCase(Locale.ROOT).split("[^\\p{L}]+"))
                .filter(word -> !word.isEmpty())
                .toList();
    }
}
