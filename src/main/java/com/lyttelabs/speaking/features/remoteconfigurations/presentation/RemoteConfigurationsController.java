package com.lyttelabs.speaking.features.remoteconfigurations.presentation;

import com.lyttelabs.speaking.features.testmaterials.domain.GetMaterialsLastUpdatedUseCase;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** Remote configuration for the mobile app. */
@RestController
@RequestMapping("/api/v1/speaking/remote-configurations")
public class RemoteConfigurationsController {

    private final GetMaterialsLastUpdatedUseCase getMaterialsLastUpdated;

    public RemoteConfigurationsController(GetMaterialsLastUpdatedUseCase getMaterialsLastUpdated) {
        this.getMaterialsLastUpdated = getMaterialsLastUpdated;
    }

    @GetMapping
    public RemoteConfigurationsResponse getRemoteConfigurations() {
        return new RemoteConfigurationsResponse(getMaterialsLastUpdated.execute().orElse(null));
    }
}
