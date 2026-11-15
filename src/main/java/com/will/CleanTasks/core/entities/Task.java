package com.will.CleanTasks.core.entities;

import java.time.LocalDate;

public record Task(
        Long id,
        String title,
        String description,
        boolean isCompleted,
        LocalDate createdAt
) {

    public static Task create(String title, String description) {
        return new Task(
                null,
                title,
                description,
                false,
                LocalDate.now()
        );
    }

}
