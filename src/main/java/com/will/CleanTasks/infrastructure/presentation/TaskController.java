package com.will.CleanTasks.infrastructure.presentation;

import com.will.CleanTasks.core.entities.Task;
import com.will.CleanTasks.core.usecases.Task.CreateTaskCase;
import com.will.CleanTasks.core.usecases.Task.FindAllTasksCase;
import com.will.CleanTasks.core.usecases.Task.FindByIdCase;
import com.will.CleanTasks.infrastructure.dtos.request.CreateTaskRequest;
import com.will.CleanTasks.infrastructure.dtos.response.TaskResponse;
import com.will.CleanTasks.infrastructure.mapper.CreateTaskDtoMapper;
import com.will.CleanTasks.infrastructure.mapper.UserEntityMapper;
import com.will.CleanTasks.infrastructure.persistence.UserEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final CreateTaskCase createTask;
    private final FindAllTasksCase findAllTasksCase;
    private final FindByIdCase findByIdCase;
    private final CreateTaskDtoMapper dtoMapper;
    private final UserEntityMapper userMapper;

    @PostMapping()
    public ResponseEntity<TaskResponse> createTask(@RequestBody CreateTaskRequest req, @AuthenticationPrincipal UserEntity user) {
        Task newTask = createTask.execute(req.title(), req.description(), user.getId());

        return new ResponseEntity<>(dtoMapper.toResponse(newTask), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<TaskResponse>> findAllTasks() {
        List<Task> tasks = findAllTasksCase.execute();

        return new ResponseEntity<>(
                tasks.stream().map(dtoMapper::toResponse).toList(),
                HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskResponse> findById(@PathVariable("id") Long id) {
        Task task = findByIdCase.execute(id);

        return new ResponseEntity<>(dtoMapper.toResponse(task), HttpStatus.OK);
    }

}
