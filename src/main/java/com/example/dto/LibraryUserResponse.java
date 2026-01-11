package com.example.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LibraryUserResponse {
    private boolean success;
    private String message;
    private Long userId;
    private String email;
    private String fullName;
    private String error;
}

