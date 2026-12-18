package com.app.Ecomm.App.service;

import com.app.Ecomm.App.dto.OrderItemsDto;
import com.app.Ecomm.App.dto.OrderResponse;
import com.app.Ecomm.App.entity.*;
import com.app.Ecomm.App.repository.CartRepository;
import com.app.Ecomm.App.repository.OrderRepository;
import com.app.Ecomm.App.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final CartRepository cartRepository;

    public Optional<OrderResponse> createOrder(String userid) {
        // 1. Validate user
        User user = userRepository.findById(Long.valueOf(userid))
                .orElseThrow(() -> new RuntimeException("User not found"));

        // 2. Get cart items and ensure cart is not empty
        List<CartItem> cartItems = cartRepository.findByUser(user);
        if (cartItems.isEmpty()) {
            throw new RuntimeException("Cannot create order: Cart is empty");
        }

        // 3. Create new Order entity (NOT OrderResponse!)
        Order order = new Order();
        order.setUser(user);
        order.setStatus(OrderStatus.CONFIRMED);

        // 4. Convert CartItems to OrderItems and calculate total
        double totalAmount = 0.0;
        List<OrderItem> orderItemsList = new ArrayList<>();

        for (CartItem cartItem : cartItems) {
            OrderItem orderItem = new OrderItem();
            orderItem.setProduct(cartItem.getProduct());
            orderItem.setQuantity(cartItem.getQuantity());
            // Store unit price on OrderItem so subTotal = price * quantity works cleanly
            orderItem.setPrice(cartItem.getProduct().getPrice());
            orderItem.setOrder(order);

            orderItemsList.add(orderItem);
            totalAmount += cartItem.getPrice(); // Already unitPrice * quantity
        }

        order.setTotalAmount(totalAmount);
        order.setItemList(orderItemsList);

        // 5. Save Order (CascadeType.ALL saves all OrderItems automatically)
        Order savedOrder = orderRepository.save(order);

        // 6. Clear cart items
        cartRepository.deleteByUser(user);

        // 7. Map entity to DTO and return
        return Optional.of(mapToOrderResponse(savedOrder));
    }

    private OrderResponse mapToOrderResponse(Order order) {
        List<OrderItemsDto> itemDtos = order.getItemList().stream()
                .map(orderItem -> {
                    OrderItemsDto dto = new OrderItemsDto();
                    dto.setOrderId(order.getId());
                    dto.setProductId(orderItem.getProduct().getId());
                    dto.setPrice(orderItem.getPrice());
                    dto.setQuantity(orderItem.getQuantity());
                    dto.setSubTotal(orderItem.getPrice() * orderItem.getQuantity());
                    return dto;
                })
                .toList();

        OrderResponse response = new OrderResponse();
        response.setId(order.getId());
        response.setStatus(order.getStatus());
        response.setOrderItems(itemDtos);
        response.setTotalAmount(order.getTotalAmount());
        response.setOrderDate(order.getCreatedAt());
        return response;
    }
}
