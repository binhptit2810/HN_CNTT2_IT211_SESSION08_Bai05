package com.attraction.session08_bai05.exception;

public class MarketClosedException
        extends RuntimeException {

    public MarketClosedException(String message) {
        super(message);
    }
}