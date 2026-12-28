package com.lyttelabs.speaking.features.progress.presentation;

import com.lyttelabs.speaking.features.progress.domain.GetUserProgressUseCase;
import com.lyttelabs.speaking.shared.domain.Language;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/speaking")
public class SpeakingProgressController {

    private final GetUserProgressUseCase getUserProgress;

    public SpeakingProgressController(GetUserProgressUseCase getUserProgress) {
        this.getUserProgress = getUserProgress;
    }

    /** {@code userId} is optional: the demo falls back to the seeded demo user. */
    @GetMapping("/progress")
    public ProgressResponse getProgress(@RequestParam(required = false) Long userId, Language language) {
        return ProgressResponse.from(getUserProgress.execute(userId, language));
    }
}
