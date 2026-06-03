package com.example.cricket.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuthResponse {
    private String token;
    // FIX: Removed inline default "Bearer" — Lombok @Builder ignores field defaults.
    // tokenType is now always set explicitly via the builder in AuthServiceImpl.
    private String tokenType;
    private String username;
    private String email;
    private String role;
}
