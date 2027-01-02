package com.app.Ecomm.App.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class CartRequest {

    @NotNull(message="Product Id is required")
    private Long productId;

    @NotNull(message="Quantity should not be null")
    @Positive(message="Quantity must be atleast 1")
    private Integer quantity;
}
