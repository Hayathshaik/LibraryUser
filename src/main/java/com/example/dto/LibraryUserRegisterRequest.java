package com.example.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LibraryUserRegisterRequest {
    private String email;
    private String password;
    private String fullName;
    private String phoneNumber;
    private String role;
    private String created_at;

}

