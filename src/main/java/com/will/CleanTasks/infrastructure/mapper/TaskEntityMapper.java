package com.will.CleanTasks.infrastructure.mapper;

import com.will.CleanTasks.core.entities.Task;
import com.will.CleanTasks.core.entities.User;
import com.will.CleanTasks.infrastructure.persistence.TaskEntity;
import org.springframework.stereotype.Component;

@Component
public class TaskEntityMapper {

    private final UserEntityMapper userMapper;

    public TaskEntityMapper(UserEntityMapper userMapper) {
        this.userMapper = userMapper;
    }

    public TaskEntity toEntity(Task task, User user) {
        return new TaskEntity(
                task.id(),
                task.title(),
                task.description(),
                task.isCompleted(),
                task.createdAt(),
                userMapper.toEntity(user)
        );
    }

    public TaskEntity toEntity(Task task) { // TODO: Apagar quando configurar o spring security pra puxar o usuário
        return new TaskEntity(
                task.id(),
                task.title(),
                task.description(),
                task.isCompleted(),
                task.createdAt(),
                null
        );
    }

    public Task toDomain(TaskEntity entity) {
        return new Task(
                entity.getId(),
                entity.getTitle(),
                entity.getDescription(),
                entity.isCompleted(),
                entity.getCreatedAt(),
                entity.getUser().getId()
        );
    }



}
