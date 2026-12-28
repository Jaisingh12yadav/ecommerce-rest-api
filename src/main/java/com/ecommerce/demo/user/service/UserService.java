package com.ecommerce.demo.user.service;

import com.ecommerce.demo.user.dto.RegisterRequestDTO;
import com.ecommerce.demo.user.dto.UserResponseDTO;
import com.ecommerce.demo.user.entity.User;
import com.ecommerce.demo.user.mapper.UserMapper;
import com.ecommerce.demo.user.repository.UserRepository;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository,
                       PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UserResponseDTO register(RegisterRequestDTO request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already registered");
        }

        User user = UserMapper.toEntity(request);

        user.setPassword(passwordEncoder.encode(request.getPassword()));

        User savedUser = userRepository.save(user);

        return UserMapper.toResponseDTO(savedUser);
    }
}