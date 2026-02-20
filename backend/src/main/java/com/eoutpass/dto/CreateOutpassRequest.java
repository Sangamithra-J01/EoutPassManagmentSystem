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
public class CreateOutpassRequest {
    private LocalDateTime fromDateTime;
    private LocalDateTime toDateTime;
    private String reason;
    private String documentUrl;
}
