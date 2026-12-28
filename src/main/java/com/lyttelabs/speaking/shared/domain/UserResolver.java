package com.lyttelabs.speaking.shared.domain;

import com.lyttelabs.speaking.shared.config.SpeakingProperties;
import org.springframework.stereotype.Service;

/**
 * Decides which user a request acts for. The demo has no authentication, so a missing
 * userId falls back to the seeded demo user.
 */
@Service
public class UserResolver {

    private final UserRepository userRepository;
    private final SpeakingProperties properties;

    public UserResolver(UserRepository userRepository, SpeakingProperties properties) {
        this.userRepository = userRepository;
        this.properties = properties;
    }

    public long resolve(Long requestedUserId) {
        long userId = requestedUserId != null ? requestedUserId : properties.demoUserId();
        if (!userRepository.existsById(userId)) {
            throw new ResourceNotFoundException("User " + userId + " not found");
        }
        return userId;
    }
}
