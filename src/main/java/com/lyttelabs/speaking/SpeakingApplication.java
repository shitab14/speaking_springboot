package com.lyttelabs.speaking;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class SpeakingApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpeakingApplication.class, args);
    }
}
