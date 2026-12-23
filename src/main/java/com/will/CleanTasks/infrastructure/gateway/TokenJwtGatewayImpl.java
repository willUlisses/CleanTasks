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
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.Date;

@Component
@RequiredArgsConstructor
public class TokenJwtGatewayImpl implements TokenJwtGateway {

    @Value("${cleantasks.jwt.secret.key}")
    private String secretKey;

    @Override
    public String generateToken(User user) {
        try {
            Algorithm algorithm = Algorithm.HMAC256(secretKey);

            return JWT.create()
                    .withSubject(user.id().toString())
                    .withIssuedAt(Date.from(Instant.now()))
                    .withIssuer("marcador-api")
                    .withExpiresAt(generateExpirationDate())
                    .sign(algorithm);


        } catch (JWTCreationException exception) {
            throw new JWTCreationException("Erro ao gerar token JWT: ", exception);
        }
    }

    @Override
    public String validateToken(String token) {
        try {
            Algorithm algorithm = Algorithm.HMAC256(secretKey);

            return JWT.require(algorithm)
                    .withIssuer("CleanTasks")
                    .build()
                    .verify(token)
                    .getSubject();
        } catch (JWTVerificationException exception) {
            throw new JWTVerificationException("Erro ao verificar token JWT: ", exception);
        }
    }

    private Instant generateExpirationDate() {
        return LocalDateTime.now().plusDays(5).toInstant(ZoneOffset.of("-03:00"));
    }

}
