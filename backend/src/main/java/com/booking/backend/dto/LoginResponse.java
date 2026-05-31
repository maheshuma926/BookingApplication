package com.booking.backend.dto;

public record LoginResponse(String token, long expiresInSeconds) {
}

