package com.management.notes.presentation.request;

import com.management.notes.domain.entity.User;

public final class UserMapper {
    public static User toEntity(UserDto dto) {
        User response = new User();
        response.setName(dto.getName());
        response.setLastName(dto.getLastName());
        response.setEmail(dto.getEmail());
        response.setPassword(dto.getPassword());

        return response;
    }
}
