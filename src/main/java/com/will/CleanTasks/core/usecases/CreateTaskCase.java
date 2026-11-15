package com.will.CleanTasks.core.usecases;

import com.will.CleanTasks.core.command.CreateTaskCommand;
import com.will.CleanTasks.core.entities.Task;

public interface CreateTaskCase {

    Task execute(CreateTaskCommand cmd);

}
