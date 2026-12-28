package com.lyttelabs.speaking.shared.domain;

/** Thrown when a requested user or test material does not exist. */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }
}
