package com.will.CleanTasks.core.usecases.Task;

import com.will.CleanTasks.core.entities.Task;
import com.will.CleanTasks.core.gateway.TaskGateway;

import java.time.LocalDate;


public class CreateTaskCaseImpl implements CreateTaskCase {

    private final TaskGateway taskGateway;

    public CreateTaskCaseImpl(TaskGateway taskGateway) {
        this.taskGateway = taskGateway;
    }

    @Override
    public Task execute(String title, String description, Long userId) {
        return taskGateway.createTask(new Task(
                null,
                title,
                description,
                false,
                LocalDate.now(),
                userId
        ));
    }


}
