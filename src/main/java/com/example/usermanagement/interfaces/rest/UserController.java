package com.example.usermanagement.interfaces.rest;

import com.example.usermanagement.application.dto.UserDTO;
import com.example.usermanagement.application.service.UserApplicationService;
import com.example.usermanagement.interfaces.dto.ApiResponse;
import com.example.usermanagement.interfaces.dto.CreateUserRequest;
import com.example.usermanagement.interfaces.dto.UpdateUserRequest;
import com.example.usermanagement.interfaces.dto.UserResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * REST Controller for User management
 */
@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserApplicationService userApplicationService;

    public UserController(UserApplicationService userApplicationService) {
        this.userApplicationService = userApplicationService;
    }

    /**
     * Create a new user
     * POST /api/users
     */
    @PostMapping
    public ResponseEntity<ApiResponse<UserResponse>> createUser(@Valid @RequestBody CreateUserRequest request) {
        UserDTO userDTO = userApplicationService.createUser(request.toCommand());
        UserResponse response = UserResponse.fromDTO(userDTO);
        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(ApiResponse.success("User created successfully", response));
    }

    /**
     * Get user by ID
     * GET /api/users/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<UserResponse>> getUserById(@PathVariable String id) {
        UserDTO userDTO = userApplicationService.getUserById(id);
        UserResponse response = UserResponse.fromDTO(userDTO);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    /**
     * Get all users
     * GET /api/users
     */
    @GetMapping
    public ResponseEntity<ApiResponse<List<UserResponse>>> getAllUsers(
            @RequestParam(required = false, defaultValue = "false") boolean activeOnly) {
        List<UserDTO> users = activeOnly
            ? userApplicationService.getAllActiveUsers()
            : userApplicationService.getAllUsers();
        List<UserResponse> responses = users.stream()
            .map(UserResponse::fromDTO)
            .collect(Collectors.toList());
        return ResponseEntity.ok(ApiResponse.success(responses));
    }

    /**
     * Update user
     * PUT /api/users/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<UserResponse>> updateUser(
            @PathVariable String id,
            @Valid @RequestBody UpdateUserRequest request) {
        UserDTO userDTO = userApplicationService.updateUser(id, request.toCommand());
        UserResponse response = UserResponse.fromDTO(userDTO);
        return ResponseEntity.ok(ApiResponse.success("User updated successfully", response));
    }

    /**
     * Activate user
     * PUT /api/users/{id}/activate
     */
    @PutMapping("/{id}/activate")
    public ResponseEntity<ApiResponse<Void>> activateUser(@PathVariable String id) {
        userApplicationService.activateUser(id);
        return ResponseEntity.ok(ApiResponse.success("User activated successfully", null));
    }

    /**
     * Deactivate user
     * PUT /api/users/{id}/deactivate
     */
    @PutMapping("/{id}/deactivate")
    public ResponseEntity<ApiResponse<Void>> deactivateUser(@PathVariable String id) {
        userApplicationService.deactivateUser(id);
        return ResponseEntity.ok(ApiResponse.success("User deactivated successfully", null));
    }

    /**
     * Delete user
     * DELETE /api/users/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteUser(@PathVariable String id) {
        userApplicationService.deleteUser(id);
        return ResponseEntity.ok(ApiResponse.success("User deleted successfully", null));
    }
}
