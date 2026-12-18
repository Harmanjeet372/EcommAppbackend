package com.app.Ecomm.App.dto;

import com.app.Ecomm.App.entity.OrderStatus;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class OrderResponse {
    private Long id;
    private OrderStatus status;
    private List<OrderItemsDto> orderItems;
    private Double totalAmount;
    private LocalDateTime orderDate;
}
