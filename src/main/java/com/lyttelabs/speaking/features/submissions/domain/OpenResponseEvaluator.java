package com.lyttelabs.speaking.features.submissions.domain;

import com.lyttelabs.speaking.features.testmaterials.domain.TestMaterial;

/**
 * Scores a spoken open response. Implementations live in the Network layer so the evaluator
 * (dummy today, AI API / MCP later) can be swapped without touching the use cases.
 */
public interface OpenResponseEvaluator {

    EvaluationResult evaluate(TestMaterial material, String transcript);
}
