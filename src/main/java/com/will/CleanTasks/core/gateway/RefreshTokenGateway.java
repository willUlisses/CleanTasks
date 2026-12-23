package com.will.CleanTasks.core.gateway;

import com.will.CleanTasks.core.entities.RefreshToken;

import java.util.Optional;

public interface RefreshTokenGateway {

    RefreshToken save(RefreshToken refreshToken);
    Optional<RefreshToken> findByToken(String token);
    void revokeAllTokensByUserId(Long userId);

}
