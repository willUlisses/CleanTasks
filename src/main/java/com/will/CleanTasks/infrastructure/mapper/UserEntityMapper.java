package com.will.CleanTasks.infrastructure.mapper;

import com.will.CleanTasks.core.entities.User;
import com.will.CleanTasks.infrastructure.persistence.UserEntity;
import org.springframework.stereotype.Component;

@Component
public class UserEntityMapper {

    public UserEntity toEntity(User user) {
        return new UserEntity(
                user.id(),
                user.email(),
                user.password(),
                null
        );
    }

    public User toDomain(UserEntity user) {
        return new User(
                user.getId(),
                user.getEmail(),
                user.getPassword()
        );
    }

}
