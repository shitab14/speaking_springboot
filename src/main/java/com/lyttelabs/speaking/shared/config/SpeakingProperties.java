package com.lyttelabs.speaking.shared.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Tunable settings for the Speaking skill (see {@code speaking.*} in application.yml).
 *
 * @param demoUserId            user acting on requests that do not send a userId (no auth in the demo)
 * @param consistencyWindowDays number of days (including today) used for the Consistency % metric
 */
@ConfigurationProperties(prefix = "speaking")
public record SpeakingProperties(long demoUserId, int consistencyWindowDays) {
}
