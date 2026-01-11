package com.example.service;

import com.example.entity.User;
import com.example.repository.LibraryUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    @Autowired
    private LibraryUserRepository libraryUserRepository;

    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public User register(String email, String password, String fullName, String phoneNumber, String role) throws Exception {
        // Validate input
        if (email == null || email.trim().isEmpty()) {
            throw new Exception("Email cannot be empty");
        }
        if (password == null || password.trim().isEmpty()) {
            throw new Exception("Password cannot be empty");
        }
        if (fullName == null || fullName.trim().isEmpty()) {
            throw new Exception("Full name cannot be empty");
        }
        if (phoneNumber == null || phoneNumber.trim().isEmpty()) {
            throw new Exception("Full name cannot be empty");
        }
        if (role == null || role.trim().isEmpty()) {
            throw new Exception("Password cannot be empty");
        }



        // Check if email already exists
        if (libraryUserRepository.existsByEmail(email)) {
            throw new Exception("Email already registered");
        }

        // Create and save new user
        User user = new User();
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(password));
        user.setFullName(fullName);
        user.setPhoneNumber(phoneNumber);
        user.setRole(role);

        return libraryUserRepository.save(user);
    }

    public User login(String email, String password) throws Exception {
        // Validate input
        if (email == null || email.trim().isEmpty()) {
            throw new Exception("Email cannot be empty");
        }
        if (password == null || password.trim().isEmpty()) {
            throw new Exception("Password cannot be empty");
        }

        // Find user by email
        Optional<User> userOptional = libraryUserRepository.findByEmail(email);
        if (userOptional.isEmpty()) {
            throw new Exception("User not found");
        }

        User user = userOptional.get();

        // Verify password
        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new Exception("Invalid password");
        }

        return user;
    }


}

