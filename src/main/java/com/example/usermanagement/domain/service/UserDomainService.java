package com.example.usermanagement.domain.service;

import com.example.usermanagement.domain.model.Email;
import com.example.usermanagement.domain.repository.UserRepository;

/**
 * User Domain Service
 * Handles domain logic that doesn't naturally fit within entities
 */
public class UserDomainService {
    private final UserRepository userRepository;

    public UserDomainService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    /**
     * Check if email is unique
     */
    public void ensureEmailIsUnique(Email email) {
        if (userRepository.existsByEmail(email)) {
            throw new IllegalStateException("Email already exists: " + email.getValue());
        }
    }

    /**
     * Check if username is unique
     */
    public void ensureUsernameIsUnique(String username) {
        if (userRepository.existsByUsername(username)) {
            throw new IllegalStateException("Username already exists: " + username);
        }
    }

    /**
     * Check if email is unique excluding a specific user
     */
    public void ensureEmailIsUnique(Email email, String excludeUserId) {
        userRepository.findByEmail(email).ifPresent(user -> {
            if (!user.getId().getValue().equals(excludeUserId)) {
                throw new IllegalStateException("Email already exists: " + email.getValue());
            }
        });
    }

    /**
     * Check if username is unique excluding a specific user
     */
    public void ensureUsernameIsUnique(String username, String excludeUserId) {
        userRepository.findByUsername(username).ifPresent(user -> {
            if (!user.getId().getValue().equals(excludeUserId)) {
                throw new IllegalStateException("Username already exists: " + username);
            }
        });
    }
}
