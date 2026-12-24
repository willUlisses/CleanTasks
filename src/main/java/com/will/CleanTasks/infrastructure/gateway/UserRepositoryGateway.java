package com.will.CleanTasks.infrastructure.gateway;

import com.will.CleanTasks.core.entities.User;
import com.will.CleanTasks.core.exceptions.ConflictException;
import com.will.CleanTasks.core.gateway.UserGateway;
import com.will.CleanTasks.infrastructure.mapper.UserEntityMapper;
import com.will.CleanTasks.infrastructure.persistence.UserEntity;
import com.will.CleanTasks.infrastructure.persistence.UserRepository;
import org.springframework.stereotype.Component;

@Component
public class UserRepositoryGateway implements UserGateway {

    private final UserRepository userRepository;
    private final UserEntityMapper userMapper;

    public UserRepositoryGateway(UserRepository userRepository, UserEntityMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    @Override
    public boolean existsById(Long userId) {
        return userRepository.existsById(userId);
    }

    @Override
    public boolean existsByEmail(String email) {
        return userRepository.existsByEmail(email);
    }

    @Override
    public User save(User user) {

        UserEntity userEntity = userMapper.toEntity(user);

        if (userRepository.existsByEmail(userEntity.getEmail())) {
            throw new ConflictException("User already exists");
        }

        return userMapper.toDomain(userRepository.save(userEntity));
    }
}
