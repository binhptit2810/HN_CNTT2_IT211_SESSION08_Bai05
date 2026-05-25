package com.attraction.session08_bai05.service.impl;

import com.attraction.session08_bai05.entity.StockOrder;
import com.attraction.session08_bai05.exception.MarginViolationException;
import com.attraction.session08_bai05.repository.StockOrderRepository;
import com.attraction.session08_bai05.service.PlaceOrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PlaceOrderServiceImpl
        implements PlaceOrderService {

    private final StockOrderRepository
            stockOrderRepository;

    @Override
    public void placeOrder(
            String username,
            String stockCode,
            Integer quantity,
            Double price,
            String orderType
    ) {

        double referencePrice = 100.0;

        double percent =
                Math.abs(price - referencePrice)
                        / referencePrice * 100;

        if (percent > 7) {
            throw new MarginViolationException(
                    "Gia dat vuot bien do 7%"
            );
        }

        StockOrder order =
                StockOrder.builder()
                        .stockCode(stockCode)
                        .quantity(quantity)
                        .price(price)
                        .orderType(orderType)
                        .build();

        stockOrderRepository.save(order);
    }
}