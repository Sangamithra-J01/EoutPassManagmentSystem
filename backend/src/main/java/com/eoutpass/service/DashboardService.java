package com.eoutpass.service;

import com.eoutpass.dto.DashboardStatsDto;
import com.eoutpass.model.OutpassStatus;
import com.eoutpass.repository.OutpassRequestRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DashboardService {

    private final OutpassRequestRepository outpassRepository;

    public DashboardStatsDto getStats() {
        Long totalRequests = outpassRepository.count();
        Long approvedRequests = outpassRepository.countByStatus(OutpassStatus.APPROVED);
        Long rejectedRequests = outpassRepository.countByStatus(OutpassStatus.REJECTED);
        Long pendingRequests = outpassRepository.countByStatus(OutpassStatus.PENDING);

        Double approvalRate = totalRequests > 0 
                ? (approvedRequests.doubleValue() / totalRequests) * 100 
                : 0.0;

        return DashboardStatsDto.builder()
                .totalRequests(totalRequests)
                .approvedRequests(approvedRequests)
                .rejectedRequests(rejectedRequests)
                .pendingRequests(pendingRequests)
                .approvalRate(approvalRate)
                .averageApprovalTime(0L)
                .build();
    }

    public DashboardStatsDto getStudentStats(Long studentId) {
        Long totalRequests = outpassRepository.count();
        Long approvedRequests = outpassRepository.countApprovedByStudentId(studentId);
        Long rejectedRequests = outpassRepository.countRejectedByStudentId(studentId);
        Long pendingRequests = outpassRepository.countPendingByStudentId(studentId);

        Double approvalRate = totalRequests > 0 
                ? (approvedRequests.doubleValue() / totalRequests) * 100 
                : 0.0;

        return DashboardStatsDto.builder()
                .totalRequests(totalRequests)
                .approvedRequests(approvedRequests)
                .rejectedRequests(rejectedRequests)
                .pendingRequests(pendingRequests)
                .approvalRate(approvalRate)
                .averageApprovalTime(0L)
                .build();
    }
}
