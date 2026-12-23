package com.will.CleanTasks.core.entities;

import java.time.Instant;
import java.util.UUID;

public record RefreshToken(
        UUID id,
        String token,
        User user,
        Instant expiresAt,
        boolean revoked
        ) {

    public boolean isExpired() {
        return Instant.now().isAfter(expiresAt);
    }

    public boolean isValid() {
        return !this.revoked && !isExpired();
    }

}
