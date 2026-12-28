package com.lyttelabs.speaking.features.submissions.presentation;

import com.lyttelabs.speaking.features.submissions.domain.SubmitOpenResponseUseCase;
import com.lyttelabs.speaking.features.submissions.domain.SubmitStandardTestUseCase;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/speaking/submissions")
public class SpeakingSubmissionsController {

    private final SubmitStandardTestUseCase submitStandardTest;
    private final SubmitOpenResponseUseCase submitOpenResponse;

    public SpeakingSubmissionsController(SubmitStandardTestUseCase submitStandardTest,
                                         SubmitOpenResponseUseCase submitOpenResponse) {
        this.submitStandardTest = submitStandardTest;
        this.submitOpenResponse = submitOpenResponse;
    }

    @PostMapping("/standard")
    public SubmissionResponse submitStandard(@Valid @RequestBody StandardSubmissionRequest request) {
        return SubmissionResponse.from(submitStandardTest.execute(request.toCommand()));
    }

    @PostMapping("/open-response")
    public SubmissionResponse submitOpenResponse(@Valid @RequestBody OpenResponseSubmissionRequest request) {
        return SubmissionResponse.from(submitOpenResponse.execute(request.toCommand()));
    }
}
