package com.example.usermanagement.application.dto;

/**
 * Command to update an existing user
 */
public class UpdateUserCommand {
    private String username;
    private String email;
    private String fullName;

    public UpdateUserCommand() {
    }

    public UpdateUserCommand(String username, String email, String fullName) {
        this.username = username;
        this.email = email;
        this.fullName = fullName;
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
}
