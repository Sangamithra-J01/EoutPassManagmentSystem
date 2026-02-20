package com.eoutpass.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "outpass_requests")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OutpassRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "student_id", nullable = false)
    private User student;

    @Column(nullable = false)
    private LocalDateTime fromDateTime;

    @Column(nullable = false)
    private LocalDateTime toDateTime;

    @Column(nullable = false, length = 500)
    private String reason;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OutpassStatus status;

    private String wardenRemarks;

    @ManyToOne
    @JoinColumn(name = "warden_id")
    private User warden;

    @Column(columnDefinition = "LONGTEXT")
    private String qrCode;

    private LocalDateTime entryTime;

    private LocalDateTime exitTime;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    @Column(nullable = false)
    @Builder.Default
    private Boolean entryVerified = false;

    private String documentUrl;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
        status = OutpassStatus.PENDING;
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
