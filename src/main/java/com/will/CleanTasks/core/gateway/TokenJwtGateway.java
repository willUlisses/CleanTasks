package com.will.CleanTasks.core.gateway;

import com.will.CleanTasks.core.entities.User;

public interface TokenJwtGateway {

    String generateToken(User user);
    String validateToken(String token);


}
