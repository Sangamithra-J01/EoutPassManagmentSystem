package com.eoutpass.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OutpassRequestDto {
    private Long id;
    private Long studentId;
    private String studentName;
    private String studentEmail;
    private String hostelBlock;
    private String roomNumber;
    private LocalDateTime fromDateTime;
    private LocalDateTime toDateTime;
    private String reason;
    private String status;
    private String wardenRemarks;
    private String qrCode;
    private LocalDateTime entryTime;
    private LocalDateTime exitTime;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Boolean entryVerified;
    private String documentUrl;
}
