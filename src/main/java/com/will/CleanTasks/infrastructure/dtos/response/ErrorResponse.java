package com.will.CleanTasks.infrastructure.dtos.response;


public record ErrorResponse(
        String message,
        Integer code
) {

}
