package com.noah.expenses.splitwise_clone.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.noah.expenses.splitwise_clone.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
    
}
