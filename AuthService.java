package com.jobportal.service;

import com.jobportal.dto.LoginRequest;
import com.jobportal.dto.RegisterRequest;
import com.jobportal.model.User;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public interface AuthService {
    User registerSeeker(RegisterRequest request);
    User registerRecruiter(RegisterRequest request);
    User login(LoginRequest request, HttpServletRequest httpRequest, HttpServletResponse httpResponse);
    User getCurrentUser(String email);
}
