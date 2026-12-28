package com.lyttelabs.speaking.features.remoteconfigurations.presentation;

import java.time.LocalDateTime;

/**
 * Settings the mobile app reads at start-up. More entries will be added here over time.
 *
 * <p>{@code materialsLastUpdatedAt} is an opaque version marker of the study materials; it is null
 * only when there are no materials.
 */
public record RemoteConfigurationsResponse(LocalDateTime materialsLastUpdatedAt) {
}
