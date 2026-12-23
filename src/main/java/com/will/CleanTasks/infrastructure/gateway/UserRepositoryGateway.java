package com.will.CleanTasks.infrastructure.gateway;

import com.will.CleanTasks.core.gateway.UserGateway;
import com.will.CleanTasks.infrastructure.persistence.UserRepository;
import org.springframework.stereotype.Component;

@Component
public class UserRepositoryGateway implements UserGateway {

    private final UserRepository userRepository;

    public UserRepositoryGateway(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public boolean existsById(Long userId) {
        return userRepository.existsById(userId);
    }
}
