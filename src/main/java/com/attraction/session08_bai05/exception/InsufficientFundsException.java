package com.attraction.session08_bai05.exception;

public class InsufficientFundsException
        extends RuntimeException {

    public InsufficientFundsException(
            String message
    ) {
        super(message);
    }
}