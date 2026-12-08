package com.will.CleanTasks.core.usecases;

import com.will.CleanTasks.core.entities.Task;

public interface FindByIdCase {

    Task execute(Long taskId);

}
