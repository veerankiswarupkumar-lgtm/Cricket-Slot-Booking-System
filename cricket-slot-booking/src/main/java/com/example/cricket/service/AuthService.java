package com.example.cricket.service;

import com.example.cricket.dto.request.LoginRequest;
import com.example.cricket.dto.request.RegisterRequest;
import com.example.cricket.dto.response.AuthResponse;

public interface AuthService {
    AuthResponse login(LoginRequest request);
    AuthResponse register(RegisterRequest request);
}
