package com.will.CleanTasks.core.gateway;

import com.will.CleanTasks.core.entities.User;

public interface TokenJwtGateway {


    String generateAccessToken(User user);
    String generateRefreshToken(User user);
    String validateAcessTokenAndExtractSubject(String token);
    String validateRefreshTokenAndExtractSubject(String token);


}
