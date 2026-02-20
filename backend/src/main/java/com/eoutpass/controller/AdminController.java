package com.eoutpass.controller;

import com.eoutpass.dto.ApiResponse;
import com.eoutpass.dto.DashboardStatsDto;
import com.eoutpass.dto.UserDto;
import com.eoutpass.service.DashboardService;
import com.eoutpass.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
@Tag(name = "Admin", description = "Admin Management APIs")
public class AdminController {

    private final UserService userService;
    private final DashboardService dashboardService;

    @GetMapping("/dashboard/stats")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Get dashboard statistics")
    public ResponseEntity<ApiResponse<DashboardStatsDto>> getDashboardStats() {
        DashboardStatsDto stats = dashboardService.getStats();
        return ResponseEntity.ok(
                ApiResponse.success("Dashboard stats retrieved", stats)
        );
    }

    @GetMapping("/users/wardens")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Get all wardens")
    public ResponseEntity<ApiResponse<List<UserDto>>> getAllWardens() {
        List<UserDto> wardens = userService.getAllWardens();
        return ResponseEntity.ok(
                ApiResponse.success("Wardens retrieved", wardens)
        );
    }

    @GetMapping("/users/students")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Get all students")
    public ResponseEntity<ApiResponse<List<UserDto>>> getAllStudents() {
        List<UserDto> students = userService.getAllStudents();
        return ResponseEntity.ok(
                ApiResponse.success("Students retrieved", students)
        );
    }

    @GetMapping("/users/security")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Get all security personnel")
    public ResponseEntity<ApiResponse<List<UserDto>>> getAllSecurityPersonnel() {
        List<UserDto> security = userService.getAllSecurityPersonnel();
        return ResponseEntity.ok(
                ApiResponse.success("Security personnel retrieved", security)
        );
    }

    @DeleteMapping("/users/{userId}/deactivate")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Deactivate a user")
    public ResponseEntity<ApiResponse<String>> deactivateUser(@PathVariable Long userId) {
        userService.deactivateUser(userId);
        return ResponseEntity.ok(
                ApiResponse.success("User deactivated successfully", "User is now inactive")
        );
    }
}
