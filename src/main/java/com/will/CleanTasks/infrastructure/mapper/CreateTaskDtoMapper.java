package com.will.CleanTasks.infrastructure.mapper;

import com.will.CleanTasks.core.command.CreateTaskCommand;
import com.will.CleanTasks.core.entities.Task;
import com.will.CleanTasks.infrastructure.dtos.request.CreateTaskRequest;
import com.will.CleanTasks.infrastructure.dtos.response.TaskResponse;
import org.springframework.stereotype.Component;

@Component
public class CreateTaskDtoMapper {

    public CreateTaskCommand toCommand(CreateTaskRequest req) {
        return new CreateTaskCommand(
          req.title(),
          req.description()
        );
    }

    public TaskResponse toResponse(Task task) {
        return new TaskResponse(
                task.id(),
                task.title(),
                task.description(),
                task.isCompleted(),
                task.createdAt()
        );
    }
}
