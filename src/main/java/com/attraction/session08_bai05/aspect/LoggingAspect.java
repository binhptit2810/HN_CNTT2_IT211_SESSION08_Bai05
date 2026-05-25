package com.attraction.session08_bai05.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.annotation.*;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Order(1)
@Slf4j
public class LoggingAspect {

    @Before("""
        execution(
        * com.attraction.session08_bai05.service.impl
        .PlaceOrderServiceImpl.placeOrder(..)
        )
    """)
    public void logOrder() {

        log.info(
                "Nhan request dat lenh chung khoan"
        );
    }
}