package com.will.CleanTasks.core.usecases;

import com.will.CleanTasks.core.command.CreateTaskCommand;
import com.will.CleanTasks.core.entities.Task;
import com.will.CleanTasks.core.gateway.TaskGateway;


public class CreateTaskCaseImpl implements CreateTaskCase {

    private final TaskGateway taskGateway;

    public CreateTaskCaseImpl(TaskGateway taskGateway) {
        this.taskGateway = taskGateway;
    }

    @Override
    public Task execute(CreateTaskCommand cmd) {
        return taskGateway.createTask(Task.create(cmd.title(), cmd.description()));
    }


}
