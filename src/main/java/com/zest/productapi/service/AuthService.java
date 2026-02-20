package com.zest.productapi.service;

import com.zest.productapi.dto.auth.RegisterRequest;
import com.zest.productapi.dto.auth.LoginRequest;
import com.zest.productapi.dto.auth.AuthResponse;

public interface AuthService {

    void register(RegisterRequest request);

    AuthResponse login(LoginRequest request);
}