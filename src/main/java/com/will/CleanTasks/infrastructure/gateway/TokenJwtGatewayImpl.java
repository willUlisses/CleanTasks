package com.will.CleanTasks.infrastructure.gateway;

import com.will.CleanTasks.core.entities.User;
import com.will.CleanTasks.core.gateway.TokenJwtGateway;
import org.springframework.stereotype.Component;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTCreationException;
import com.auth0.jwt.exceptions.JWTVerificationException;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;

@Component
@RequiredArgsConstructor
public class TokenJwtGatewayImpl implements TokenJwtGateway {

    @Value("${cleantasks.jwt.secret.key}")
    private final String SECRET_KEY;

    private final Date TODAY = Date.from(Instant.now());

    @Override
    public String generateAccessToken(User user) {
        return createToken(user, "access", Instant.now().plus(15, ChronoUnit.MINUTES));
    }

    @Override
    public String generateRefreshToken(User user) {
        return createToken(user, "refresh", Instant.now().plus(5, ChronoUnit.DAYS));
    }

    @Override
    public String validateAcessTokenAndExtractSubject(String token) {
        return validateToken(token, "access");
    }

    @Override
    public String validateRefreshTokenAndExtractSubject(String token) {
        return validateToken(token, "refresh");
    }

    private String createToken(User user, String tokenType, Instant expiresAt) {
        try {
            Algorithm algorithm = Algorithm.HMAC256(SECRET_KEY);

            return JWT.create()
                    .withSubject(user.id().toString())
                    .withClaim("type", tokenType)
                    .withIssuedAt(TODAY)
                    .withIssuer("cleantasks-api")
                    .withExpiresAt(expiresAt)
                    .sign(algorithm);


        } catch (JWTCreationException exception) {
            throw new JWTCreationException("Erro ao gerar token JWT: ", exception);
        }
    }


    private String validateToken(String token, String expectedType) {
        try {
            Algorithm algorithm = Algorithm.HMAC256(SECRET_KEY);

            return JWT.require(algorithm)
                    .withIssuer("CleanTasks")
                    .withClaim("type", expectedType)
                    .build()
                    .verify(token)
                    .getSubject();
        } catch (JWTVerificationException exception) {
            throw new JWTVerificationException("Erro ao verificar token JWT: ", exception);
        }
    }

}
