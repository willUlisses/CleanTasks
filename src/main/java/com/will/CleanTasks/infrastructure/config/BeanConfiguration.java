package com.will.CleanTasks.infrastructure.config;

import com.will.CleanTasks.core.gateway.TaskGateway;
import com.will.CleanTasks.core.gateway.UserGateway;
import com.will.CleanTasks.core.usecases.Task.FindAllTasksCase;
import com.will.CleanTasks.core.usecases.Task.FindAllTasksCaseImpl;
import com.will.CleanTasks.core.usecases.Task.FindByIdCase;
import com.will.CleanTasks.core.usecases.Task.FindByIdCaseImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import com.will.CleanTasks.core.usecases.Task.CreateTaskCase;
import com.will.CleanTasks.core.usecases.Task.CreateTaskCaseImpl;

@Configuration
public class BeanConfiguration {

    @Bean
    public CreateTaskCase createTaskUseCase(TaskGateway taskGateway, UserGateway userGateway) {
        return new CreateTaskCaseImpl(taskGateway, userGateway);
    }

    @Bean
    public FindAllTasksCase findAllTasksUseCase(TaskGateway taskGateway) {
        return new FindAllTasksCaseImpl(taskGateway);
    }

    @Bean
    public FindByIdCase findByIdUseCase(TaskGateway taskGateway) {
        return new FindByIdCaseImpl(taskGateway);
    }



}
