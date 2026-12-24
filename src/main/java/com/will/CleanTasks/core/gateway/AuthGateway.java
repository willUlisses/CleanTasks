package com.will.CleanTasks.core.gateway;

import com.will.CleanTasks.core.entities.User;

public interface AuthGateway {

    boolean existsByEmail(String email);
    User registerUser(User user);

}
