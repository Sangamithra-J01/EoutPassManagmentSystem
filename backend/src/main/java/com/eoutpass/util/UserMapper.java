package com.eoutpass.util;

import com.eoutpass.dto.UserDto;
import com.eoutpass.model.User;

public class UserMapper {
    
    public static UserDto toDto(User user) {
        return UserDto.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .role(user.getRole().name())
                .hostelBlock(user.getHostelBlock())
                .roomNumber(user.getRoomNumber())
                .createdAt(user.getCreatedAt())
                .build();
    }
}
