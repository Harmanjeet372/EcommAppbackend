package com.app.Ecomm.App.dto;

import lombok.Data;

@Data
public class CartRequest {
    private Long productId;
    private Integer quantity;


}
