package com.attraction.session08_bai05.exception;

public class MarginViolationException
        extends RuntimeException {

    public MarginViolationException(
            String message
    ) {
        super(message);
    }
}