package com.will.CleanTasks.infrastructure.config;

import com.will.CleanTasks.core.gateway.TaskGateway;
import com.will.CleanTasks.core.usecases.FindAllTasksCase;
import com.will.CleanTasks.core.usecases.FindAllTasksCaseImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import com.will.CleanTasks.core.usecases.CreateTaskCase;
import com.will.CleanTasks.core.usecases.CreateTaskCaseImpl;

@Configuration
public class BeanConfiguration {

    @Bean
    public CreateTaskCase createTaskUseCase(TaskGateway taskGateway) {
        return new CreateTaskCaseImpl(taskGateway);
    }

    @Bean
    public FindAllTasksCase findAllTasksUseCase(TaskGateway taskGateway) {
        return new FindAllTasksCaseImpl(taskGateway);
    }



}
