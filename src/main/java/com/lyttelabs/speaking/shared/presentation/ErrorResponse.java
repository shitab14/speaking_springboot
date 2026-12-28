package com.lyttelabs.speaking.shared.presentation;

import java.util.List;

/** Uniform error body returned by every endpoint. */
public record ErrorResponse(int status, String message, List<String> details) {

    public static ErrorResponse of(int status, String message) {
        return new ErrorResponse(status, message, List.of());
    }
}
