package com.example.order_service.controller;

import com.example.order_service.dto.CreateOrderRequest;
import com.example.order_service.entity.Order;
import com.example.order_service.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @PostMapping
    public Order create(@Valid @RequestBody CreateOrderRequest request) {
        return service.create(request.getUserId(), request.getAmount());
    }

    @GetMapping("/user/{userId}")
    public Page<Order> getOrders(@PathVariable Long userId, Pageable pageable) {
        return service.getOrders(userId, pageable);
    }
}
