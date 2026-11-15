package com.will.CleanTasks.infrastructure.dtos.request;

import java.time.LocalDate;

public record TaskDto(
        Long id,
        String title,
        String description,
        boolean isCompleted,
        LocalDate createdAt
) {
}
