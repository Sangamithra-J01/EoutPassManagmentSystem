package com.eoutpass.repository;

import com.eoutpass.model.OutpassRequest;
import com.eoutpass.model.OutpassStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface OutpassRequestRepository extends JpaRepository<OutpassRequest, Long> {
    Page<OutpassRequest> findByStudentId(Long studentId, Pageable pageable);
    Page<OutpassRequest> findByStatus(OutpassStatus status, Pageable pageable);
    Page<OutpassRequest> findByStatusAndFromDateTimeBetween(
            OutpassStatus status,
            LocalDateTime startDate,
            LocalDateTime endDate,
            Pageable pageable
    );
    
    Long countByStatus(OutpassStatus status);
    
    @Query("SELECT COUNT(o) FROM OutpassRequest o WHERE o.status = 'APPROVED' AND o.student.id = ?1")
    Long countApprovedByStudentId(Long studentId);
    
    @Query("SELECT COUNT(o) FROM OutpassRequest o WHERE o.status = 'REJECTED' AND o.student.id = ?1")
    Long countRejectedByStudentId(Long studentId);
    
    @Query("SELECT COUNT(o) FROM OutpassRequest o WHERE o.status = 'PENDING' AND o.student.id = ?1")
    Long countPendingByStudentId(Long studentId);
    
    List<OutpassRequest> findByEntryVerifiedFalseAndFromDateTimeBeforeAndToDateTimeAfter(
            LocalDateTime now1,
            LocalDateTime now2
    );
    
    Optional<OutpassRequest> findByQrCode(String qrCode);
    
    Page<OutpassRequest> findAll(Pageable pageable);
}
