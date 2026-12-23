package com.will.CleanTasks.core.usecases.Task;

import com.will.CleanTasks.core.entities.Task;
import com.will.CleanTasks.core.gateway.TaskGateway;
import com.will.CleanTasks.core.exceptions.NotFoundException;

public class FindByIdCaseImpl implements FindByIdCase {

    private final TaskGateway taskGateway;

    public  FindByIdCaseImpl(TaskGateway taskGateway) {
        this.taskGateway = taskGateway;
    }

    @Override
    public Task execute(Long taskId) {
        return taskGateway.findTaskById(taskId)
                .orElseThrow(() -> new NotFoundException("Task not found with the current id"));
    }
}
