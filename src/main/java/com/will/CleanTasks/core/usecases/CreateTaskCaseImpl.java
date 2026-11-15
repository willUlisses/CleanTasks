package com.will.CleanTasks.core.usecases;

import com.will.CleanTasks.core.command.CreateTaskCommand;
import com.will.CleanTasks.core.entities.Task;


public class CreateTaskCaseImpl implements CreateTaskCase {

    @Override
    public Task execute(CreateTaskCommand cmd) {
        return Task.create(cmd.title(), cmd.description());
    }


}
