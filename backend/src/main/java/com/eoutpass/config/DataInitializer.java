package com.eoutpass.config;

import com.eoutpass.model.OutpassRequest;
import com.eoutpass.model.OutpassStatus;
import com.eoutpass.model.Role;
import com.eoutpass.model.User;
import com.eoutpass.repository.OutpassRequestRepository;
import com.eoutpass.repository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDateTime;

@Configuration
@Slf4j
public class DataInitializer {

    @Bean
    public CommandLineRunner initDatabase(UserRepository userRepository, 
                                         OutpassRequestRepository outpassRepository,
                                         PasswordEncoder passwordEncoder) {
        return args -> {
            // Check if data already exists
            if (userRepository.findByEmail("student1@eoutpass.com").isPresent()) {
                log.info("Sample data already exists. Skipping initialization.");
                return;
            }

            log.info("Initializing sample data...");

            // Password encoded: password123
            String encodedPassword = passwordEncoder.encode("password123");

            // Create Students
            User student1 = User.builder()
                    .name("John Student")
                    .email("student1@eoutpass.com")
                    .password(encodedPassword)
                    .role(Role.STUDENT)
                    .hostelBlock("A")
                    .roomNumber("101")
                    .isActive(true)
                    .build();

            User student2 = User.builder()
                    .name("Jane Student")
                    .email("student2@eoutpass.com")
                    .password(encodedPassword)
                    .role(Role.STUDENT)
                    .hostelBlock("B")
                    .roomNumber("201")
                    .isActive(true)
                    .build();

            User student3 = User.builder()
                    .name("Bob Student")
                    .email("student3@eoutpass.com")
                    .password(encodedPassword)
                    .role(Role.STUDENT)
                    .hostelBlock("C")
                    .roomNumber("301")
                    .isActive(true)
                    .build();

            // Create Wardens
            User warden1 = User.builder()
                    .name("Mr. Warden One")
                    .email("warden1@eoutpass.com")
                    .password(encodedPassword)
                    .role(Role.WARDEN)
                    .hostelBlock("A")
                    .roomNumber("001")
                    .isActive(true)
                    .build();

            User warden2 = User.builder()
                    .name("Ms. Warden Two")
                    .email("warden2@eoutpass.com")
                    .password(encodedPassword)
                    .role(Role.WARDEN)
                    .hostelBlock("B")
                    .roomNumber("002")
                    .isActive(true)
                    .build();

            // Create Admin
            User admin = User.builder()
                    .name("Admin User")
                    .email("admin@eoutpass.com")
                    .password(encodedPassword)
                    .role(Role.ADMIN)
                    .hostelBlock("ADMIN")
                    .roomNumber("ADMIN")
                    .isActive(true)
                    .build();

            // Create Security Personnel
            User security = User.builder()
                    .name("Security Guard")
                    .email("security@eoutpass.com")
                    .password(encodedPassword)
                    .role(Role.SECURITY)
                    .hostelBlock("GATE")
                    .roomNumber("GATE")
                    .isActive(true)
                    .build();

            // Save all users
            userRepository.save(student1);
            userRepository.save(student2);
            userRepository.save(student3);
            userRepository.save(warden1);
            userRepository.save(warden2);
            userRepository.save(admin);
            userRepository.save(security);

            // Create sample outpass requests
            OutpassRequest outpass1 = OutpassRequest.builder()
                    .student(student1)
                    .warden(warden1)
                    .fromDateTime(LocalDateTime.now().plusDays(1))
                    .toDateTime(LocalDateTime.now().plusDays(2))
                    .reason("Visit to home town")
                    .status(OutpassStatus.PENDING)
                    .build();

            OutpassRequest outpass2 = OutpassRequest.builder()
                    .student(student2)
                    .warden(warden1)
                    .fromDateTime(LocalDateTime.now().plusDays(1))
                    .toDateTime(LocalDateTime.now().plusDays(3))
                    .reason("Medical appointment")
                    .status(OutpassStatus.APPROVED)
                    .build();

            OutpassRequest outpass3 = OutpassRequest.builder()
                    .student(student3)
                    .warden(warden2)
                    .fromDateTime(LocalDateTime.now().plusHours(1))
                    .toDateTime(LocalDateTime.now().plusHours(5))
                    .reason("College event")
                    .status(OutpassStatus.REJECTED)
                    .wardenRemarks("Outside college campus not allowed")
                    .build();

            // Save outpass requests
            outpassRepository.save(outpass1);
            outpassRepository.save(outpass2);
            outpassRepository.save(outpass3);

            log.info("✅ Sample data initialized successfully!");
            log.info("Test Credentials:");
            log.info("  Student: student1@eoutpass.com / password123");
            log.info("  Warden: warden1@eoutpass.com / password123");
            log.info("  Admin: admin@eoutpass.com / password123");
            log.info("  Security: security@eoutpass.com / password123");
        };
    }
}
