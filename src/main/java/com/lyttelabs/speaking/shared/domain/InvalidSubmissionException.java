package com.lyttelabs.speaking.shared.domain;

/** Thrown when a submission does not fit the test material it targets. */
public class InvalidSubmissionException extends RuntimeException {

    public InvalidSubmissionException(String message) {
        super(message);
    }
}
