
package com.ecommerce.demo.order.controller;

import com.ecommerce.demo.order.dto.OrderItemResponse;
import com.ecommerce.demo.order.dto.OrderResponse;
import com.ecommerce.demo.order.entity.Order;
import com.ecommerce.demo.order.entity.OrderItem;
import com.ecommerce.demo.order.repository.OrderItemRepository;
import com.ecommerce.demo.order.service.OrderService;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;
    private final OrderItemRepository orderItemRepository;

    public OrderController(
            OrderService orderService,
            OrderItemRepository orderItemRepository) {

        this.orderService = orderService;
        this.orderItemRepository = orderItemRepository;
    }

    // Place Order
    @PostMapping("/place")
    public ResponseEntity<OrderResponse> placeOrder(
            Authentication authentication) {

        String email = authentication.getName();

        Order order = orderService.placeOrder(email);

        return ResponseEntity.ok(convertToResponse(order));
    }

    // Get All My Orders
    @GetMapping("/my-orders")
    public ResponseEntity<List<OrderResponse>> getMyOrders(
            Authentication authentication) {

        String email = authentication.getName();

        List<Order> orders = orderService.getMyOrders(email);

        List<OrderResponse> responses = orders.stream()
                .map(this::convertToResponse)
                .toList();

        return ResponseEntity.ok(responses);
    }

    // Get Single Order Details
    @GetMapping("/{orderId}")
    public ResponseEntity<OrderResponse> getOrderDetails(
            @PathVariable Long orderId,
            Authentication authentication) {

        String email = authentication.getName();

        Order order = orderService.getOrderDetails(orderId, email);

        return ResponseEntity.ok(convertToResponse(order));
    }

    // Cancel Order
    @PutMapping("/{orderId}/cancel")
    public ResponseEntity<OrderResponse> cancelOrder(
            @PathVariable Long orderId,
            Authentication authentication) {

        String email = authentication.getName();

        Order order = orderService.cancelOrder(orderId, email);

        return ResponseEntity.ok(convertToResponse(order));
    }

    // Convert Order Entity to DTO
    private OrderResponse convertToResponse(Order order) {

        List<OrderItem> orderItems =
                orderItemRepository.findByOrder_Id(order.getId());

        List<OrderItemResponse> items = orderItems.stream()
                .map(item -> new OrderItemResponse(
                        item.getProduct().getId(),
                        item.getProduct().getName(),
                        item.getQuantity(),
                        item.getPrice()
                ))
                .toList();

        return new OrderResponse(
                order.getId(),
                order.getTotalAmount(),
                order.getStatus(),
                order.getCreatedAt(),
                items
        );
    }
}
