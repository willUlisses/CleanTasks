package com.will.CleanTasks.infrastructure.gateway;

import com.will.CleanTasks.core.entities.Task;
import com.will.CleanTasks.core.gateway.TaskGateway;
import com.will.CleanTasks.infrastructure.exceptions.NotFoundException;
import com.will.CleanTasks.infrastructure.persistence.TaskRepository;
import com.will.CleanTasks.infrastructure.mapper.TaskEntityMapper;
import com.will.CleanTasks.infrastructure.persistence.TaskEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class TaskRepositoryGateway implements TaskGateway {

    private final TaskRepository taskRepository;
    private final TaskEntityMapper mapper;

    @Override
    public Task createTask(Task task) {
        TaskEntity entity = taskRepository.save(mapper.toEntity(task));
        return mapper.toDomain(entity);
    }

    @Override
    public List<Task> findAllTasks() {
        List<TaskEntity> tasks = taskRepository.findAll();
        return tasks.stream().map(mapper::toDomain).toList();
    }

    @Override
    public Task findTaskById(Long id) {
        TaskEntity entity = taskRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Task not found."));

        return mapper.toDomain(entity);
    }


}
