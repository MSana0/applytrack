package com.marium.applytrack.auth;

import java.time.Instant;

public record UserResponse(
        Long id,
        String email,
        String fullName,
        Instant createdAt
) {}