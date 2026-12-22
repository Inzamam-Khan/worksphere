package com.worksphere.dto;

public record AuthResponse(
    String accessToken,
    String tokenType,
    String email,
    String role
) {}