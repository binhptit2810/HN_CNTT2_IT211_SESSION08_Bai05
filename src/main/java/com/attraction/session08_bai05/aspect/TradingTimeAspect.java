package com.attraction.session08_bai05.aspect;

import com.attraction.session08_bai05.exception.MarketClosedException;
import org.aspectj.lang.annotation.*;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.time.LocalTime;

@Aspect
@Component
@Order(2)
public class TradingTimeAspect {

    @Before("""
        execution(
        * com.attraction.session08_bai05.service.impl
        .PlaceOrderServiceImpl.placeOrder(..)
        )
    """)
    public void checkTradingTime() {

        LocalTime now = LocalTime.now();

        if (now.isBefore(LocalTime.of(9,0))
                || now.isAfter(LocalTime.of(15,0))) {

            throw new MarketClosedException(
                    "Thi truong da dong cua"
            );
        }
    }
}