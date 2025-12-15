package com.example.usermanagement.application.service;

import com.example.usermanagement.application.dto.CreateUserCommand;
import com.example.usermanagement.application.dto.UpdateUserCommand;
import com.example.usermanagement.application.dto.UserDTO;
import com.example.usermanagement.domain.model.Email;
import com.example.usermanagement.domain.model.User;
import com.example.usermanagement.domain.model.UserId;
import com.example.usermanagement.domain.repository.UserRepository;
import com.example.usermanagement.domain.service.UserDomainService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * User Application Service
 * Orchestrates use cases and coordinates domain objects
 */
@Service
@Transactional
public class UserApplicationService {

    private final UserRepository userRepository;
    private final UserDomainService userDomainService;

    public UserApplicationService(UserRepository userRepository, UserDomainService userDomainService) {
        this.userRepository = userRepository;
        this.userDomainService = userDomainService;
    }

    /**
     * Create a new user
     */
    public UserDTO createUser(CreateUserCommand command) {
        Email email = Email.of(command.getEmail());

        // Check uniqueness
        userDomainService.ensureEmailIsUnique(email);
        userDomainService.ensureUsernameIsUnique(command.getUsername());

        // Create and save user
        User user = User.create(command.getUsername(), email, command.getFullName());
        User savedUser = userRepository.save(user);

        return UserDTO.fromDomain(savedUser);
    }

    /**
     * Update an existing user
     */
    public UserDTO updateUser(String userId, UpdateUserCommand command) {
        UserId id = UserId.of(userId);
        User user = userRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("User not found: " + userId));

        Email email = Email.of(command.getEmail());

        // Check uniqueness excluding current user
        userDomainService.ensureEmailIsUnique(email, userId);
        userDomainService.ensureUsernameIsUnique(command.getUsername(), userId);

        // Update user
        user.update(command.getUsername(), email, command.getFullName());
        User savedUser = userRepository.save(user);

        return UserDTO.fromDomain(savedUser);
    }

    /**
     * Get user by ID
     */
    @Transactional(readOnly = true)
    public UserDTO getUserById(String userId) {
        UserId id = UserId.of(userId);
        User user = userRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("User not found: " + userId));
        return UserDTO.fromDomain(user);
    }

    /**
     * Get all users
     */
    @Transactional(readOnly = true)
    public List<UserDTO> getAllUsers() {
        return userRepository.findAll().stream()
            .map(UserDTO::fromDomain)
            .collect(Collectors.toList());
    }

    /**
     * Get all active users
     */
    @Transactional(readOnly = true)
    public List<UserDTO> getAllActiveUsers() {
        return userRepository.findAllActive().stream()
            .map(UserDTO::fromDomain)
            .collect(Collectors.toList());
    }

    /**
     * Activate a user
     */
    public void activateUser(String userId) {
        UserId id = UserId.of(userId);
        User user = userRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("User not found: " + userId));
        user.activate();
        userRepository.save(user);
    }

    /**
     * Deactivate a user
     */
    public void deactivateUser(String userId) {
        UserId id = UserId.of(userId);
        User user = userRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("User not found: " + userId));
        user.deactivate();
        userRepository.save(user);
    }

    /**
     * Delete a user
     */
    public void deleteUser(String userId) {
        UserId id = UserId.of(userId);
        if (!userRepository.findById(id).isPresent()) {
            throw new IllegalArgumentException("User not found: " + userId);
        }
        userRepository.deleteById(id);
    }
}
