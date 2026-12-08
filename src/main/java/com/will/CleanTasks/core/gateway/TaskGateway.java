package com.will.CleanTasks.core.gateway;

import com.will.CleanTasks.core.entities.Task;

import java.util.List;
import java.util.Optional;

public interface TaskGateway {

    Task createTask(Task task);

    List<Task> findAllTasks();

    Optional<Task> findTaskById(Long id);

}
