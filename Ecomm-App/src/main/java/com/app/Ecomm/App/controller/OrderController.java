package com.app.Ecomm.App.controller;

import com.app.Ecomm.App.dto.OrderResponse;
import com.app.Ecomm.App.entity.Order;
import com.app.Ecomm.App.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<OrderResponse> createOrder(@RequestHeader("X-User-id") String userid) {

        OrderResponse orderResponse = orderService.createOrder(userid);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(orderResponse);
    }




}
