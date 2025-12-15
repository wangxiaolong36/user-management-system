package com.example.usermanagement.domain.repository;

import com.example.usermanagement.domain.model.Email;
import com.example.usermanagement.domain.model.User;
import com.example.usermanagement.domain.model.UserId;

import java.util.List;
import java.util.Optional;

/**
 * User Repository Interface
 * Defines the contract for User persistence operations
 */
public interface UserRepository {

    /**
     * Save a user
     */
    User save(User user);

    /**
     * Find a user by ID
     */
    Optional<User> findById(UserId id);

    /**
     * Find a user by email
     */
    Optional<User> findByEmail(Email email);

    /**
     * Find a user by username
     */
    Optional<User> findByUsername(String username);

    /**
     * Find all users
     */
    List<User> findAll();

    /**
     * Find all active users
     */
    List<User> findAllActive();

    /**
     * Delete a user by ID
     */
    void deleteById(UserId id);

    /**
     * Check if a user exists by email
     */
    boolean existsByEmail(Email email);

    /**
     * Check if a user exists by username
     */
    boolean existsByUsername(String username);
}
