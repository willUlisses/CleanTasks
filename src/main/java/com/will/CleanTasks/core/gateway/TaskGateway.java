package com.will.CleanTasks.core.gateway;

import com.will.CleanTasks.core.entities.Task;

import java.util.List;

public interface TaskGateway {

    Task createTask(Task task);

    List<Task> findAllTasks();

    Task findTaskById(Long id);

}
