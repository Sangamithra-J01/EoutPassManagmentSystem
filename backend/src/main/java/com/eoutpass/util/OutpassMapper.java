package com.eoutpass.util;

import com.eoutpass.dto.OutpassRequestDto;
import com.eoutpass.model.OutpassRequest;

public class OutpassMapper {
    
    public static OutpassRequestDto toDto(OutpassRequest request) {
        return OutpassRequestDto.builder()
                .id(request.getId())
                .studentId(request.getStudent().getId())
                .studentName(request.getStudent().getName())
                .studentEmail(request.getStudent().getEmail())
                .hostelBlock(request.getStudent().getHostelBlock())
                .roomNumber(request.getStudent().getRoomNumber())
                .fromDateTime(request.getFromDateTime())
                .toDateTime(request.getToDateTime())
                .reason(request.getReason())
                .status(request.getStatus().name())
                .wardenRemarks(request.getWardenRemarks())
                .qrCode(request.getQrCode())
                .entryTime(request.getEntryTime())
                .exitTime(request.getExitTime())
                .createdAt(request.getCreatedAt())
                .updatedAt(request.getUpdatedAt())
                .entryVerified(request.getEntryVerified())
                .documentUrl(request.getDocumentUrl())
                .build();
    }
}
