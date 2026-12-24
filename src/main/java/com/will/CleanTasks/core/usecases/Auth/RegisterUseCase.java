package com.will.CleanTasks.core.usecases.Auth;

import com.will.CleanTasks.core.entities.User;

public interface RegisterUseCase {

    User execute(String email, String password);

}
