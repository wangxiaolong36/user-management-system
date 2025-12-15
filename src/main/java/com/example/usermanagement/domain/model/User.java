package com.example.usermanagement.domain.model;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * User Domain Entity
 * Represents a user in the system with rich domain behavior
 */
public class User {
    private UserId id;
    private String username;
    private Email email;
    private String fullName;
    private boolean active;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    private User() {
        // For frameworks
    }

    private User(UserId id, String username, Email email, String fullName) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.fullName = fullName;
        this.active = true;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    /**
     * Factory method to create a new User
     */
    public static User create(String username, Email email, String fullName) {
        validateUsername(username);
        validateFullName(fullName);
        return new User(UserId.generate(), username, email, fullName);
    }

    /**
     * Reconstitute a User from persistence
     */
    public static User reconstitute(UserId id, String username, Email email, String fullName,
                                    boolean active, LocalDateTime createdAt, LocalDateTime updatedAt) {
        User user = new User();
        user.id = id;
        user.username = username;
        user.email = email;
        user.fullName = fullName;
        user.active = active;
        user.createdAt = createdAt;
        user.updatedAt = updatedAt;
        return user;
    }

    /**
     * Update user information
     */
    public void update(String username, Email email, String fullName) {
        validateUsername(username);
        validateFullName(fullName);
        this.username = username;
        this.email = email;
        this.fullName = fullName;
        this.updatedAt = LocalDateTime.now();
    }

    /**
     * Activate the user
     */
    public void activate() {
        this.active = true;
        this.updatedAt = LocalDateTime.now();
    }

    /**
     * Deactivate the user
     */
    public void deactivate() {
        this.active = false;
        this.updatedAt = LocalDateTime.now();
    }

    private static void validateUsername(String username) {
        if (username == null || username.isBlank()) {
            throw new IllegalArgumentException("Username cannot be null or empty");
        }
        if (username.length() < 3 || username.length() > 50) {
            throw new IllegalArgumentException("Username must be between 3 and 50 characters");
        }
    }

    private static void validateFullName(String fullName) {
        if (fullName == null || fullName.isBlank()) {
            throw new IllegalArgumentException("Full name cannot be null or empty");
        }
    }

    // Getters
    public UserId getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public Email getEmail() {
        return email;
    }

    public String getFullName() {
        return fullName;
    }

    public boolean isActive() {
        return active;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return Objects.equals(id, user.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", username='" + username + '\'' +
                ", email=" + email +
                ", fullName='" + fullName + '\'' +
                ", active=" + active +
                '}';
    }
}
