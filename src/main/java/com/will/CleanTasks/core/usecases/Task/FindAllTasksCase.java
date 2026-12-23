package com.will.CleanTasks.core.usecases;

import com.will.CleanTasks.core.entities.Task;

import java.util.List;

public interface FindAllTasksCase {

    List<Task> execute();

}
