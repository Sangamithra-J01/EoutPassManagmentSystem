package com.eoutpass.controller;

import com.eoutpass.dto.ApiResponse;
import com.eoutpass.service.OutpassService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/security")
@RequiredArgsConstructor
@Tag(name = "Security", description = "QR Code Scanning and Gate Verification APIs")
public class SecurityController {

    private final OutpassService outpassService;

    @PostMapping("/verify-entry")
    @PreAuthorize("hasRole('SECURITY')")
    @Operation(summary = "Scan QR code for entry verification")
    public ResponseEntity<ApiResponse<String>> verifyEntry(@RequestParam String qrCode) {
        outpassService.markEntryTime(qrCode);
        return ResponseEntity.ok(
                ApiResponse.success("Entry verified successfully", "Entry time recorded")
        );
    }

    @PostMapping("/verify-exit")
    @PreAuthorize("hasRole('SECURITY')")
    @Operation(summary = "Scan QR code for exit verification")
    public ResponseEntity<ApiResponse<String>> verifyExit(@RequestParam String qrCode) {
        outpassService.markExitTime(qrCode);
        return ResponseEntity.ok(
                ApiResponse.success("Exit verified successfully", "Exit time recorded")
        );
    }
}
