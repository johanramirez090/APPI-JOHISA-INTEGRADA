package com.johisa.api.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.johisa.api.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
    boolean existsByUsername(String username);
    boolean existsByEmail(String email);
}
