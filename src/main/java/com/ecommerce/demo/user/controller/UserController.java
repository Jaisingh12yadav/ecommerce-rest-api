package com.ecommerce.demo.user.controller;

import com.ecommerce.demo.user.dto.RegisterRequestDTO;
import com.ecommerce.demo.user.dto.UserResponseDTO;
import com.ecommerce.demo.user.service.UserService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponseDTO> register(
            @Valid @RequestBody RegisterRequestDTO request) {

        UserResponseDTO response = userService.register(request);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
}