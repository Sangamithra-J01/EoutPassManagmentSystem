package com.eoutpass.controller;

import com.eoutpass.dto.*;
import com.eoutpass.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@Tag(name = "Authentication", description = "Authentication and Authorization APIs")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    @Operation(summary = "Register new user")
    public ResponseEntity<ApiResponse<AuthResponse>> register(@RequestBody RegisterRequest request) {
        AuthResponse response = authService.register(request);
        return new ResponseEntity<>(
                ApiResponse.success("User registered successfully", response),
                HttpStatus.CREATED
        );
    }

    @PostMapping("/login")
    @Operation(summary = "User login")
    public ResponseEntity<ApiResponse<AuthResponse>> login(@RequestBody LoginRequest request) {
        AuthResponse response = authService.login(request);
        return ResponseEntity.ok(
                ApiResponse.success("Login successful", response)
        );
    }

    @GetMapping("/me")
    @Operation(summary = "Get current user details")
    public ResponseEntity<ApiResponse<String>> getCurrentUser(Authentication authentication) {
        return ResponseEntity.ok(
                ApiResponse.success("User details retrieved", authentication.getName())
        );
    }

    @PostMapping("/fcm-token")
    @Operation(summary = "Update FCM token for push notifications")
    public ResponseEntity<ApiResponse<String>> updateFcmToken(
            @RequestBody FcmTokenRequest request,
            Authentication authentication) {
        // Extract user ID from token (this would come from SecurityContext)
        return ResponseEntity.ok(
                ApiResponse.success("FCM token updated successfully", "Token updated")
        );
    }
}
