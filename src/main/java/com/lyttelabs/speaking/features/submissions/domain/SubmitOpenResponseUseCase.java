package com.lyttelabs.speaking.features.submissions.domain;

import com.lyttelabs.speaking.features.testmaterials.domain.TestMaterial;
import com.lyttelabs.speaking.features.testmaterials.domain.TestMaterialRepository;
import com.lyttelabs.speaking.features.testmaterials.domain.TestType;
import com.lyttelabs.speaking.shared.domain.InvalidSubmissionException;
import com.lyttelabs.speaking.shared.domain.ResourceNotFoundException;
import com.lyttelabs.speaking.shared.domain.UserResolver;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Evaluates a spoken ~200-word transcript for Accuracy and Grammar, then stores the result. */
@Service
@Transactional
public class SubmitOpenResponseUseCase {

    private final UserResolver userResolver;
    private final TestMaterialRepository materialRepository;
    private final OpenResponseEvaluator evaluator;
    private final SubmissionRecorder recorder;

    public SubmitOpenResponseUseCase(UserResolver userResolver,
                                     TestMaterialRepository materialRepository,
                                     OpenResponseEvaluator evaluator,
                                     SubmissionRecorder recorder) {
        this.userResolver = userResolver;
        this.materialRepository = materialRepository;
        this.evaluator = evaluator;
        this.recorder = recorder;
    }

    public SubmissionResult execute(OpenResponseSubmissionCommand command) {
        long userId = userResolver.resolve(command.userId());
        TestMaterial material = materialRepository.findById(command.testId())
                .orElseThrow(() -> new ResourceNotFoundException("Test material " + command.testId() + " not found"));
        if (material.testType() != TestType.OPEN_RESPONSE_200_WORDS) {
            throw new InvalidSubmissionException(
                    "Test material " + material.id() + " is " + material.testType()
                            + " and must be submitted to /submissions/standard");
        }

        EvaluationResult evaluation = evaluator.evaluate(material, command.transcript());
        return recorder.record(userId, material,
                evaluation.accuracyPercentage(), evaluation.grammarPercentage(),
                command.completionTimeSeconds());
    }
}
