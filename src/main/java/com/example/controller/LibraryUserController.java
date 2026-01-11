package com.example.controller;

import com.example.dto.LibraryUserResponse;
import com.example.dto.LibraryUserLoginRequest;
import com.example.dto.LibraryUserRegisterRequest;
import com.example.entity.User;
import com.example.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class LibraryUserController {

    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<LibraryUserResponse> register(@RequestBody LibraryUserRegisterRequest request) {
        try {
            User user = authService.register(request.getEmail(), request.getPassword(), request.getFullName(), request.getPhoneNumber(), request.getRole());

            LibraryUserResponse response = LibraryUserResponse.builder()
                    .success(true)
                    .message("User registered successfully")
                    .userId(user.getId())
                    .email(user.getEmail())
                    .fullName(user.getFullName())
                    .build();

            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (Exception e) {
            LibraryUserResponse response = LibraryUserResponse.builder()
                    .success(false)
                    .message("Registration failed")
                    .error(e.getMessage())
                    .build();

            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
    }

    @PostMapping("/login")
    public ResponseEntity<LibraryUserResponse> login(@RequestBody LibraryUserLoginRequest request) {
        try {
            User user = authService.login(request.getEmail(), request.getPassword());

            LibraryUserResponse response = LibraryUserResponse.builder()
                    .success(true)
                    .message("Login successful")
                    .userId(user.getId())
                    .email(user.getEmail())
                    .fullName(user.getFullName())
                    .build();

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            LibraryUserResponse response = LibraryUserResponse.builder()
                    .success(false)
                    .message("Login failed")
                    .error(e.getMessage())
                    .build();

            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
        }
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Auth API is running");
    }
}

