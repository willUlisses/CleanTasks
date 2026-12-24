package com.will.CleanTasks.core.gateway;

public interface PasswordEncoderGateway {

    String encode(String password);
    boolean matches(String password, String encodedPassword);
}
