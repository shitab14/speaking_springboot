package com.lyttelabs.speaking.features.progress.domain;

import java.util.List;

public record UserProgress(List<MaterialProgress> materialsProgress, OverallMetrics overallMetrics) {
}
