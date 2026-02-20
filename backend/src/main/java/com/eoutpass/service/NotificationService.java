package com.eoutpass.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class NotificationService {

    public void sendApprovalNotification(String fcmToken, String studentName) {
        // Firebase Cloud Messaging Integration
        // This will be implemented when Firebase config is available
        log.info("Sending approval notification to {}", studentName);
    }

    public void sendRejectionNotification(String fcmToken, String studentName, String remarks) {
        log.info("Sending rejection notification to {}", studentName);
    }

    public void sendApprovedNotificationWithQR(String fcmToken, String studentName, String qrCode) {
        log.info("Sending QR code notification to {}", studentName);
    }
}
