package com.will.CleanTasks.core.usecases.Task;

import com.will.CleanTasks.core.entities.Task;
import com.will.CleanTasks.core.gateway.TaskGateway;
import com.will.CleanTasks.core.gateway.UserGateway;

import java.time.LocalDate;


public class CreateTaskCaseImpl implements CreateTaskCase {

    private final TaskGateway taskGateway;
    private final UserGateway userGateway;

    public CreateTaskCaseImpl(TaskGateway taskGateway, UserGateway userGateway) {
        this.taskGateway = taskGateway;
        this.userGateway = userGateway;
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
