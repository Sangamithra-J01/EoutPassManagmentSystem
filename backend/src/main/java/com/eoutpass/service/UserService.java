package com.eoutpass.service;

import com.eoutpass.dto.UserDto;
import com.eoutpass.exception.ResourceNotFoundException;
import com.eoutpass.model.Role;
import com.eoutpass.model.User;
import com.eoutpass.repository.UserRepository;
import com.eoutpass.util.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserDto getUserById(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        return UserMapper.toDto(user);
    }

    public List<UserDto> getAllWardens() {
        return userRepository.findByRole(Role.WARDEN)
                .stream()
                .map(UserMapper::toDto)
                .collect(Collectors.toList());
    }

    public List<UserDto> getAllStudents() {
        return userRepository.findByRole(Role.STUDENT)
                .stream()
                .map(UserMapper::toDto)
                .collect(Collectors.toList());
    }

    public List<UserDto> getAllSecurityPersonnel() {
        return userRepository.findByRole(Role.SECURITY)
                .stream()
                .map(UserMapper::toDto)
                .collect(Collectors.toList());
    }

    public UserDto addWarden(User wardenData) {
        if (userRepository.existsByEmail(wardenData.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        wardenData.setPassword(passwordEncoder.encode(wardenData.getPassword()));
        wardenData.setRole(Role.WARDEN);
        wardenData.setIsActive(true);

        User savedWarden = userRepository.save(wardenData);
        return UserMapper.toDto(savedWarden);
    }

    public void deactivateUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        user.setIsActive(false);
        userRepository.save(user);
    }
}
