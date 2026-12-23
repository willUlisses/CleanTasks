package com.will.CleanTasks.core.usecases.Task;

import com.will.CleanTasks.core.entities.Task;
import com.will.CleanTasks.core.gateway.TaskGateway;

import java.util.List;

public class FindAllTasksCaseImpl implements FindAllTasksCase {

    private final TaskGateway taskGateway;

    public FindAllTasksCaseImpl(TaskGateway taskGateway) {
        this.taskGateway = taskGateway;
    }

    @Override
    public List<Task> execute() {
        return taskGateway.findAllTasks();
    }
}
