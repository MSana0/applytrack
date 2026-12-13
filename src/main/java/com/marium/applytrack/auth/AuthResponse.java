package com.marium.applytrack.auth;

public record AuthResponse(
        String accessToken,
        String tokenType,
        UserResponse user
) {}