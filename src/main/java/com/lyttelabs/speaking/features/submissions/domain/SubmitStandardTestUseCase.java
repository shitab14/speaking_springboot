package com.lyttelabs.speaking.features.submissions.domain;

import com.lyttelabs.speaking.features.testmaterials.domain.TestMaterial;
import com.lyttelabs.speaking.features.testmaterials.domain.TestMaterialRepository;
import com.lyttelabs.speaking.features.testmaterials.domain.TestType;
import com.lyttelabs.speaking.shared.domain.InvalidSubmissionException;
import com.lyttelabs.speaking.shared.domain.ResourceNotFoundException;
import com.lyttelabs.speaking.shared.domain.UserResolver;
import java.util.Set;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Handles READ_ALOUD and COMPREHENSION submissions whose score the frontend already computed. */
@Service
@Transactional
public class SubmitStandardTestUseCase {

    private static final Set<TestType> STANDARD_TYPES = Set.of(TestType.READ_ALOUD, TestType.COMPREHENSION);

    private final UserResolver userResolver;
    private final TestMaterialRepository materialRepository;
    private final SubmissionRecorder recorder;

    public SubmitStandardTestUseCase(UserResolver userResolver,
                                     TestMaterialRepository materialRepository,
                                     SubmissionRecorder recorder) {
        this.userResolver = userResolver;
        this.materialRepository = materialRepository;
        this.recorder = recorder;
    }

    public SubmissionResult execute(StandardSubmissionCommand command) {
        long userId = userResolver.resolve(command.userId());
        TestMaterial material = materialRepository.findById(command.testId())
                .orElseThrow(() -> new ResourceNotFoundException("Test material " + command.testId() + " not found"));
        validate(command, material);

        // Demo decision: the frontend only sends one speech-matching score, so it is used for
        // both Accuracy and Grammar. A real grammar signal can replace this later.
        double score = command.scorePercentage();
        return recorder.record(userId, material, score, score, command.completionTimeSeconds());
    }

    private void validate(StandardSubmissionCommand command, TestMaterial material) {
        if (!STANDARD_TYPES.contains(command.testType())) {
            throw new InvalidSubmissionException(
                    command.testType() + " must be submitted to /submissions/open-response");
        }
        if (material.testType() != command.testType()) {
            throw new InvalidSubmissionException(
                    "Test material " + material.id() + " is " + material.testType()
                            + ", not " + command.testType());
        }
    }
}
