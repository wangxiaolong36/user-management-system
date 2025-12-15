package com.example.usermanagement.infrastructure.persistence;

import com.example.usermanagement.domain.model.Email;
import com.example.usermanagement.domain.model.User;
import com.example.usermanagement.domain.model.UserId;
import jakarta.persistence.*;

import java.time.LocalDateTime;

/**
 * JPA Entity for User persistence
 */
@Entity
@Table(name = "users")
public class UserJpaEntity {

    @Id
    @Column(name = "id", length = 36)
    private String id;

    @Column(name = "username", nullable = false, unique = true, length = 50)
    private String username;

    @Column(name = "email", nullable = false, unique = true, length = 100)
    private String email;

    @Column(name = "full_name", nullable = false, length = 100)
    private String fullName;

    @Column(name = "active", nullable = false)
    private boolean active;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    protected UserJpaEntity() {
        // For JPA
    }

    public UserJpaEntity(String id, String username, String email, String fullName,
                        boolean active, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.fullName = fullName;
        this.active = active;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    /**
     * Convert domain User to JPA entity
     */
    public static UserJpaEntity fromDomain(User user) {
        return new UserJpaEntity(
            user.getId().getValue(),
            user.getUsername(),
            user.getEmail().getValue(),
            user.getFullName(),
            user.isActive(),
            user.getCreatedAt(),
            user.getUpdatedAt()
        );
    }

    /**
     * Convert JPA entity to domain User
     */
    public User toDomain() {
        return User.reconstitute(
            UserId.of(this.id),
            this.username,
            Email.of(this.email),
            this.fullName,
            this.active,
            this.createdAt,
            this.updatedAt
        );
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
