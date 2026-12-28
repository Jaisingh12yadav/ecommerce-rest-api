package com.ecommerce.demo.user.mapper;

import com.ecommerce.demo.user.dto.RegisterRequestDTO;
import com.ecommerce.demo.user.dto.UserResponseDTO;
import com.ecommerce.demo.user.entity.User;

public class UserMapper {

    public static User toEntity(RegisterRequestDTO request) {

        User user = new User();

        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());

        return user;
    }

    public static UserResponseDTO toResponseDTO(User user) {

        return new UserResponseDTO(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getRole(),
                user.getCreatedAt()
        );
    }
}