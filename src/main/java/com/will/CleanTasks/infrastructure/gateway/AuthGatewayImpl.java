package com.will.CleanTasks.infrastructure.gateway;

import com.will.CleanTasks.core.entities.RefreshToken;
import com.will.CleanTasks.core.entities.User;
import com.will.CleanTasks.core.exceptions.ConflictException;
import com.will.CleanTasks.core.gateway.AuthGateway;
import com.will.CleanTasks.infrastructure.mapper.UserEntityMapper;
import com.will.CleanTasks.infrastructure.persistence.UserEntity;
import com.will.CleanTasks.infrastructure.persistence.UserRepository;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class AuthGatewayImpl implements AuthGateway {

    private final UserRepository userRepository;
    private final UserEntityMapper userMapper;

    public AuthGatewayImpl(UserRepository userRepository, UserEntityMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    @Override
    public boolean existsByEmail(String email) {
        return userRepository.existsByEmail(email);
    }

    @Override
    public User registerUser(User user) {
        UserEntity userEntity = userMapper.toEntity(user);
        return userMapper.toDomain(userRepository.save(userEntity));
    }

    @Override
    public Optional<User> findUserByEmail(String email) {
        return userRepository.findByEmail(email).map(userMapper::toDomain);
    }

    @Override
    public RefreshToken saveRefreshToken(RefreshToken refreshToken) {
        return null;
    }

    @Override
    public Optional<RefreshToken> findRefreshToken(String token) {
        return Optional.empty();
    }

    @Override
    public void revokeAllRefreshTokensByUserId(Long userId) {

    }
}
