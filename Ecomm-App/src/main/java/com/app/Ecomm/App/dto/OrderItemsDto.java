package com.app.Ecomm.App.dto;

import lombok.Data;

@Data
public class OrderItemsDto {
    private Long orderId;
    private Double price;
    private Integer quantity;
    private Long productId;
    private Double subTotal;
}
