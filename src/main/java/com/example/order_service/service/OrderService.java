package com.example.order_service.service;

import com.example.order_service.entity.*;
import com.example.order_service.exception.ResourceNotFoundException;
import com.example.order_service.repository.OrderRepository;
import com.example.order_service.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private final OrderRepository orderRepo;
    private final UserRepository userRepo;

    public OrderService(OrderRepository orderRepo, UserRepository userRepo) {
        this.orderRepo = orderRepo;
        this.userRepo = userRepo;
    }

    public Order create(Long userId, Double amount) {
        User user = userRepo.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Order order = new Order();
        order.setUser(user);
        order.setAmount(amount);
        order.setStatus(OrderStatus.CREATED);

        return orderRepo.save(order);
    }

    public Page<Order> getOrders(Long userId, Pageable pageable) {
        return orderRepo.findByUserId(userId, pageable);
    }
}
