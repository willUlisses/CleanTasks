package com.will.CleanTasks.core.entities;

public record User(
        Long id,
        String email,
        String password
) {
}
