package com.eoutpass.service;

import com.eoutpass.dto.ApproveRejectRequest;
import com.eoutpass.dto.CreateOutpassRequest;
import com.eoutpass.dto.OutpassRequestDto;
import com.eoutpass.dto.PaginatedResponse;
import com.eoutpass.exception.BadRequestException;
import com.eoutpass.exception.ResourceNotFoundException;
import com.eoutpass.model.OutpassRequest;
import com.eoutpass.model.OutpassStatus;
import com.eoutpass.model.User;
import com.eoutpass.repository.OutpassRequestRepository;
import com.eoutpass.repository.UserRepository;
import com.eoutpass.util.OutpassMapper;
import com.eoutpass.util.QrCodeGenerator;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class OutpassService {

    private final OutpassRequestRepository outpassRepository;
    private final UserRepository userRepository;
    private final NotificationService notificationService;

    @Transactional
    public OutpassRequestDto createOutpassRequest(Long studentId, CreateOutpassRequest request) {
        User student = userRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));

        if (request.getToDateTime().isBefore(request.getFromDateTime())) {
            throw new BadRequestException("End time must be after start time");
        }

        OutpassRequest outpass = OutpassRequest.builder()
                .student(student)
                .fromDateTime(request.getFromDateTime())
                .toDateTime(request.getToDateTime())
                .reason(request.getReason())
                .status(OutpassStatus.PENDING)
                .documentUrl(request.getDocumentUrl())
                .build();

        outpassRepository.save(outpass);
        return OutpassMapper.toDto(outpass);
    }

    public PaginatedResponse<OutpassRequestDto> getStudentOutpassRequests(Long studentId, Pageable pageable) {
        Page<OutpassRequest> page = outpassRepository.findByStudentId(studentId, pageable);
        return buildPaginatedResponse(page);
    }

    public PaginatedResponse<OutpassRequestDto> getPendingRequests(Pageable pageable) {
        Page<OutpassRequest> page = outpassRepository.findByStatus(OutpassStatus.PENDING, pageable);
        return buildPaginatedResponse(page);
    }

    public PaginatedResponse<OutpassRequestDto> getAllRequests(Pageable pageable) {
        Page<OutpassRequest> page = outpassRepository.findAll(pageable);
        return buildPaginatedResponse(page);
    }

    public OutpassRequestDto getOutpassDetails(Long outpassId) {
        OutpassRequest outpass = outpassRepository.findById(outpassId)
                .orElseThrow(() -> new ResourceNotFoundException("Outpass request not found"));
        return OutpassMapper.toDto(outpass);
    }

    @Transactional
    public OutpassRequestDto approveOutpass(Long outpassId, Long wardenId, ApproveRejectRequest request) {
        OutpassRequest outpass = outpassRepository.findById(outpassId)
                .orElseThrow(() -> new ResourceNotFoundException("Outpass request not found"));

        User warden = userRepository.findById(wardenId)
                .orElseThrow(() -> new ResourceNotFoundException("Warden not found"));

        outpass.setStatus(OutpassStatus.APPROVED);
        outpass.setWarden(warden);
        outpass.setWardenRemarks(request.getRemarks());
        outpass.setQrCode(QrCodeGenerator.generateQRCodeData(outpass.getId(), outpass.getStudent().getEmail()));

        OutpassRequest saved = outpassRepository.save(outpass);

        // Send notification
        if (outpass.getStudent().getFcmToken() != null) {
            notificationService.sendApprovedNotificationWithQR(
                    outpass.getStudent().getFcmToken(),
                    outpass.getStudent().getName(),
                    saved.getQrCode()
            );
        }

        return OutpassMapper.toDto(saved);
    }

    @Transactional
    public OutpassRequestDto rejectOutpass(Long outpassId, Long wardenId, ApproveRejectRequest request) {
        OutpassRequest outpass = outpassRepository.findById(outpassId)
                .orElseThrow(() -> new ResourceNotFoundException("Outpass request not found"));

        User warden = userRepository.findById(wardenId)
                .orElseThrow(() -> new ResourceNotFoundException("Warden not found"));

        outpass.setStatus(OutpassStatus.REJECTED);
        outpass.setWarden(warden);
        outpass.setWardenRemarks(request.getRemarks());

        OutpassRequest saved = outpassRepository.save(outpass);

        // Send notification
        if (outpass.getStudent().getFcmToken() != null) {
            notificationService.sendRejectionNotification(
                    outpass.getStudent().getFcmToken(),
                    outpass.getStudent().getName(),
                    request.getRemarks()
            );
        }

        return OutpassMapper.toDto(saved);
    }

    @Transactional
    public void markEntryTime(String qrCode) {
        OutpassRequest outpass = outpassRepository.findByQrCode(qrCode)
                .orElseThrow(() -> new ResourceNotFoundException("Invalid QR code"));

        if (outpass.getEntryVerified()) {
            throw new BadRequestException("Entry already verified for this outpass");
        }

        if (!outpass.getStatus().equals(OutpassStatus.APPROVED)) {
            throw new BadRequestException("Outpass is not approved");
        }

        LocalDateTime now = LocalDateTime.now();
        if (now.isBefore(outpass.getFromDateTime()) || now.isAfter(outpass.getToDateTime())) {
            throw new BadRequestException("Outpass is not valid at this time");
        }

        outpass.setEntryTime(now);
        outpass.setEntryVerified(true);
        outpassRepository.save(outpass);
    }

    @Transactional
    public void markExitTime(String qrCode) {
        OutpassRequest outpass = outpassRepository.findByQrCode(qrCode)
                .orElseThrow(() -> new ResourceNotFoundException("Invalid QR code"));

        if (!outpass.getEntryVerified()) {
            throw new BadRequestException("Entry must be verified before exit");
        }

        outpass.setExitTime(LocalDateTime.now());
        outpass.setStatus(OutpassStatus.COMPLETED);
        outpassRepository.save(outpass);
    }

    private PaginatedResponse<OutpassRequestDto> buildPaginatedResponse(Page<OutpassRequest> page) {
        List<OutpassRequestDto> content = page.getContent().stream()
                .map(OutpassMapper::toDto)
                .collect(Collectors.toList());

        return PaginatedResponse.<OutpassRequestDto>builder()
                .content(content)
                .pageNumber(page.getNumber())
                .pageSize(page.getSize())
                .totalElements(page.getTotalElements())
                .totalPages(page.getTotalPages())
                .last(page.isLast())
                .build();
    }
}
