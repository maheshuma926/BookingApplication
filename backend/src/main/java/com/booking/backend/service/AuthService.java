package com.booking.backend.service;

import com.booking.backend.audit.AuditService;
import com.booking.backend.config.AppSecurityProperties;
import com.booking.backend.dto.LoginRequest;
import com.booking.backend.dto.LoginResponse;
import com.booking.backend.security.JwtService;
import jakarta.servlet.http.HttpServletRequest;
import java.util.List;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final AppSecurityProperties securityProperties;
    private final JwtService jwtService;
    private final AuditService auditService;

    public AuthService(AppSecurityProperties securityProperties,
                       JwtService jwtService,
                       AuditService auditService) {
        this.securityProperties = securityProperties;
        this.jwtService = jwtService;
        this.auditService = auditService;
    }

    public LoginResponse login(LoginRequest request, HttpServletRequest servletRequest) {
        try {
            List<String> roles;
            if (matchesDefaultUser(request)) {
                roles = List.of(securityProperties.getDefaultRole());
            } else if (matchesAdminUser(request)) {
                roles = List.of(securityProperties.getAdminRole());
            } else {
                throw new BadCredentialsException("Invalid credentials");
            }

            auditService.record(servletRequest, "user", request.username(), "AUTH_LOGIN", "auth", request.username(), "success", null);
            return new LoginResponse(
                    jwtService.generateToken(request.username(), roles),
                    jwtService.getExpirationSeconds()
            );
        } catch (BadCredentialsException ex) {
            auditService.record(servletRequest, "user", request.username(), "AUTH_LOGIN", "auth", request.username(), "failure", "INVALID_CREDENTIALS");
            throw new BadCredentialsException("Invalid credentials");
        }
    }

    private boolean matchesDefaultUser(LoginRequest request) {
        return request.username().equals(securityProperties.getDefaultUser())
                && request.password().equals(securityProperties.getDefaultPassword());
    }

    private boolean matchesAdminUser(LoginRequest request) {
        return request.username().equals(securityProperties.getAdminUser())
                && request.password().equals(securityProperties.getAdminPassword());
    }
}

