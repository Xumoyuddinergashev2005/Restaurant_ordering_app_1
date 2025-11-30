package com.example.restaurant_ordering_app.controller;

import com.example.restaurant_ordering_app.dto.request.UserLoginDto;
import com.example.restaurant_ordering_app.dto.request.UserRegisterDto;
import com.example.restaurant_ordering_app.dto.response.MessageResponse;
import com.example.restaurant_ordering_app.dto.response.TokenResponse;
import com.example.restaurant_ordering_app.service.AuthService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@Tag(name = "Auth", description = "User authentication and registration APIs")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody @Valid UserRegisterDto dto) {
        authService.register(dto);
        return ResponseEntity.status(201).body(MessageResponse.success("User registered successfully"));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody UserLoginDto dto) {
        TokenResponse response = authService.login(dto);
        return ResponseEntity.status(200).body(response);
    }
}