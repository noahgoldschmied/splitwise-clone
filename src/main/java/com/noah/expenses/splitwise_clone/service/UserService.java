package com.noah.expenses.splitwise_clone.service;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

import com.noah.expenses.splitwise_clone.model.User;
import com.noah.expenses.splitwise_clone.repository.UserRepository;

@Service
@RequiredArgsConstructor
public class UserService {
    
    private final UserRepository userRepository;

    public User createUser(User user) {
        if (user == null) {
            throw new RuntimeException("User cannot be null");
        }
        return userRepository.save(user);
    }

    public User getUser(Long id) {
        if (id == null) {
            throw new RuntimeException("User id cannot be null");
        }
        return userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
    }
}
