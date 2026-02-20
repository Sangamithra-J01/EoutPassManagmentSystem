package com.eoutpass.controller;

import com.eoutpass.dto.ApiResponse;
import com.eoutpass.dto.ApproveRejectRequest;
import com.eoutpass.dto.CreateOutpassRequest;
import com.eoutpass.dto.OutpassRequestDto;
import com.eoutpass.dto.PaginatedResponse;
import com.eoutpass.service.OutpassService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/outpass")
@RequiredArgsConstructor
@Tag(name = "Outpass", description = "Outpass Request Management APIs")
public class OutpassController {

    private final OutpassService outpassService;

    @PostMapping("/apply")
    @PreAuthorize("hasRole('STUDENT')")
    @Operation(summary = "Student applies for outpass")
    public ResponseEntity<ApiResponse<OutpassRequestDto>> applyOutpass(
            @RequestBody CreateOutpassRequest request,
            Authentication authentication) {
        // Get student ID from session
        Long studentId = 1L; // This should come from authentication context
        OutpassRequestDto response = outpassService.createOutpassRequest(studentId, request);
        return new ResponseEntity<>(
                ApiResponse.success("Outpass request created successfully", response),
                HttpStatus.CREATED
        );
    }

    @GetMapping("/my-requests")
    @PreAuthorize("hasRole('STUDENT')")
    @Operation(summary = "Get all outpass requests of student")
    public ResponseEntity<ApiResponse<PaginatedResponse<OutpassRequestDto>>> getMyRequests(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            Authentication authentication) {
        Long studentId = 1L;
        Pageable pageable = PageRequest.of(page, size, Sort.Direction.DESC, "createdAt");
        PaginatedResponse<OutpassRequestDto> response = outpassService.getStudentOutpassRequests(studentId, pageable);
        return ResponseEntity.ok(
                ApiResponse.success("Outpass requests retrieved", response)
        );
    }

    @GetMapping("/{outpassId}")
    @Operation(summary = "Get outpass details")
    public ResponseEntity<ApiResponse<OutpassRequestDto>> getOutpassDetails(
            @PathVariable Long outpassId) {
        OutpassRequestDto response = outpassService.getOutpassDetails(outpassId);
        return ResponseEntity.ok(
                ApiResponse.success("Outpass details retrieved", response)
        );
    }

    @GetMapping("/pending/all")
    @PreAuthorize("hasRole('WARDEN')")
    @Operation(summary = "Get all pending outpass requests")
    public ResponseEntity<ApiResponse<PaginatedResponse<OutpassRequestDto>>> getPendingRequests(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.Direction.DESC, "createdAt");
        PaginatedResponse<OutpassRequestDto> response = outpassService.getPendingRequests(pageable);
        return ResponseEntity.ok(
                ApiResponse.success("Pending requests retrieved", response)
        );
    }

    @PostMapping("/{outpassId}/approve")
    @PreAuthorize("hasRole('WARDEN')")
    @Operation(summary = "Approve outpass request")
    public ResponseEntity<ApiResponse<OutpassRequestDto>> approveOutpass(
            @PathVariable Long outpassId,
            @RequestBody ApproveRejectRequest request,
            Authentication authentication) {
        Long wardenId = 1L;
        OutpassRequestDto response = outpassService.approveOutpass(outpassId, wardenId, request);
        return ResponseEntity.ok(
                ApiResponse.success("Outpass approved successfully", response)
        );
    }

    @PostMapping("/{outpassId}/reject")
    @PreAuthorize("hasRole('WARDEN')")
    @Operation(summary = "Reject outpass request")
    public ResponseEntity<ApiResponse<OutpassRequestDto>> rejectOutpass(
            @PathVariable Long outpassId,
            @RequestBody ApproveRejectRequest request,
            Authentication authentication) {
        Long wardenId = 1L;
        OutpassRequestDto response = outpassService.rejectOutpass(outpassId, wardenId, request);
        return ResponseEntity.ok(
                ApiResponse.success("Outpass rejected successfully", response)
        );
    }

    @GetMapping("/all")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Get all outpass requests (Admin)")
    public ResponseEntity<ApiResponse<PaginatedResponse<OutpassRequestDto>>> getAllRequests(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.Direction.DESC, "createdAt");
        PaginatedResponse<OutpassRequestDto> response = outpassService.getAllRequests(pageable);
        return ResponseEntity.ok(
                ApiResponse.success("All requests retrieved", response)
        );
    }
}
