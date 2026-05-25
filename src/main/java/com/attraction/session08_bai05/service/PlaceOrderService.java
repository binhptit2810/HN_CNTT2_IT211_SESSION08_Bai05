package com.attraction.session08_bai05.service;

public interface PlaceOrderService {

    void placeOrder(
            String username,
            String stockCode,
            Integer quantity,
            Double price,
            String orderType
    );
}