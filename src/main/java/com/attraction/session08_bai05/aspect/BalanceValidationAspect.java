package com.attraction.session08_bai05.aspect;

import com.attraction.session08_bai05.entity.AccountBalance;
import com.attraction.session08_bai05.exception.InsufficientFundsException;
import com.attraction.session08_bai05.repository.AccountBalanceRepository;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.annotation.*;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Order(3)
@RequiredArgsConstructor
public class BalanceValidationAspect {

    private final AccountBalanceRepository
            accountBalanceRepository;

    @Before("""
        execution(
        * com.attraction.session08_bai05.service.impl
        .PlaceOrderServiceImpl.placeOrder(..)
        )
        && args(username, stockCode,
        quantity, price, orderType)
    """)
    public void validateBalance(
            String username,
            String stockCode,
            Integer quantity,
            Double price,
            String orderType
    ) {

        AccountBalance account =
                accountBalanceRepository
                        .findById(username)
                        .orElseThrow(() ->
                                new InsufficientFundsException(
                                        "Khong tim thay tai khoan"
                                )
                        );

        double total = quantity * price;

        if (account.getCashAvailable()
                < total) {

            throw new InsufficientFundsException(
                    "So du khong du"
            );
        }
    }
}