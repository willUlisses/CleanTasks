package com.will.CleanTasks.core.gateway;

import com.will.CleanTasks.core.entities.RefreshToken;
import com.will.CleanTasks.core.entities.User;

import java.util.Optional;

public interface AuthGateway {

    boolean existsByEmail(String email);
    User registerUser(User user);

    Optional<User> findUserByEmail(String email);
    RefreshToken saveRefreshToken(RefreshToken refreshToken);
    Optional<RefreshToken> findRefreshToken(String token);
    void revokeAllRefreshTokensByUserId(Long userId);

}
