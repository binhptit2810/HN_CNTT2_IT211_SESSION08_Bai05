package com.attraction.session08_bai05.controller;

import com.attraction.session08_bai05.dto.OrderRequest;
import com.attraction.session08_bai05.service.PlaceOrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final PlaceOrderService
            placeOrderService;

    @PostMapping("/place")
    public String placeOrder(

            @RequestHeader("X-User")
            String username,

            @Valid
            @RequestBody
            OrderRequest request
    ) {

        placeOrderService.placeOrder(
                username,
                request.getStockCode(),
                request.getQuantity(),
                request.getPrice(),
                request.getOrderType()
        );

        return "Dat lenh thanh cong";
    }
}