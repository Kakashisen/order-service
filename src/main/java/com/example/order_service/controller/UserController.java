package com.example.order_service.controller;

import com.example.order_service.dto.CreateUserRequest;
import com.example.order_service.entity.User;
import com.example.order_service.service.UserService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @PostMapping
    public User create(@Valid @RequestBody CreateUserRequest request) {
        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        return service.create(user);
    }

    @GetMapping
    public Page<User> list(Pageable pageable) {
        return service.getAll(pageable);
    }
}
