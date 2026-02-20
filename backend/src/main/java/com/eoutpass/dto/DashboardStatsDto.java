package com.eoutpass.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DashboardStatsDto {
    private Long totalRequests;
    private Long approvedRequests;
    private Long rejectedRequests;
    private Long pendingRequests;
    private Double approvalRate;
    private Long averageApprovalTime; // in minutes
}
