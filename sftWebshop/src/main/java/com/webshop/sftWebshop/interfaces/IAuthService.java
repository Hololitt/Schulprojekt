package com.webshop.sftWebshop.interfaces;

import com.webshop.sftWebshop.DTOs.LoginRequest;
import com.webshop.sftWebshop.DTOs.RegisterRequest;
import jakarta.servlet.http.HttpServletRequest;

public interface IAuthService {
    void login(LoginRequest request, HttpServletRequest httpRequest);
    void register(RegisterRequest request);
}
