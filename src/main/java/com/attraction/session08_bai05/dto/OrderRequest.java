package com.attraction.session08_bai05.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class OrderRequest {

    @Pattern(
            regexp = "^[A-Z]{3}$",
            message = "Stock code phai viet hoa va dung 3 ky tu"
    )
    private String stockCode;

    @Positive(message = "Quantity phai > 0")
    private Integer quantity;

    @Positive(message = "Price phai > 0")
    private Double price;

    @NotBlank(message = "Order type khong duoc rong")
    private String orderType;

    @AssertTrue(
            message = "Quantity phai la boi so cua 100"
    )
    public boolean isValidLotSize() {
        return quantity % 100 == 0;
    }
}