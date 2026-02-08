package com.example.order_service.service;

import com.example.order_service.entity.User;
import com.example.order_service.exception.ResourceNotFoundException;
import com.example.order_service.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository repo;

    public UserService(UserRepository repo) {
        this.repo = repo;
    }

    public User create(User user) {
        return repo.save(user);
    }

    public Page<User> getAll(Pageable pageable) {
        return repo.findAll(pageable);
    }

    public User getById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }
}
