package com.will.CleanTasks.core.usecases.Auth;

import com.will.CleanTasks.core.entities.User;
import com.will.CleanTasks.core.exceptions.ConflictException;
import com.will.CleanTasks.core.gateway.AuthGateway;
import com.will.CleanTasks.core.gateway.PasswordEncoderGateway;

public class RegisterUseCaseImpl implements RegisterUseCase{

    private final AuthGateway authGateway;
    private final PasswordEncoderGateway passwordEncoderGateway;

    public RegisterUseCaseImpl(AuthGateway authGateway, PasswordEncoderGateway passwordEncoderGateway){
        this.authGateway = authGateway;
        this.passwordEncoderGateway = passwordEncoderGateway;
    }

    @Override
    public User execute(String email, String password) {
        if (authGateway.existsByEmail(email)) {
            throw new ConflictException("Email já cadastrado");
        }

        String encodedPassword = passwordEncoderGateway.encode(password);
        User newUser = new User(null, email, encodedPassword);

        return authGateway.registerUser(newUser);
    }
}
