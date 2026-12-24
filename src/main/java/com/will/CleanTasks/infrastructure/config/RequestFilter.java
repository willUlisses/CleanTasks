package com.will.CleanTasks.infrastructure.config;

import com.will.CleanTasks.infrastructure.gateway.TokenJwtGatewayImpl;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import com.will.CleanTasks.infrastructure.persistence.UserRepository;
import com.auth0.jwt.exceptions.JWTVerificationException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import jakarta.servlet.http.Cookie;

import java.io.IOException;
import java.util.Arrays;

@Component
public class RequestFilter extends OncePerRequestFilter {

    private final TokenJwtGatewayImpl tokenJwtGateway;
    private final UserRepository userRepository;

    public RequestFilter(TokenJwtGatewayImpl tokenJwtGateway, UserRepository userRepository) {
        this.tokenJwtGateway = tokenJwtGateway;
        this.userRepository = userRepository;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        String token = extractTokenFromCookie(request, "access_token");

        if (token != null) {
            try {
                String userIdStr = tokenJwtGateway.validateAcessTokenAndExtractSubject(token);
                Long userId = Long.parseLong(userIdStr);

                userRepository.findById(userId).ifPresent(userEntity -> {
                    var auth = new UsernamePasswordAuthenticationToken(
                            userEntity,
                            null,
                            userEntity.getAuthorities()
                    );
                    SecurityContextHolder.getContext().setAuthentication(auth);
                });
            } catch (JWTVerificationException | NumberFormatException e) {
                SecurityContextHolder.clearContext();
            }
        }

        filterChain.doFilter(request, response);

    }

    private String extractTokenFromCookie(HttpServletRequest request, String cookieName) {
        if (request.getCookies() == null) {
            return null;
        }
        return Arrays.stream(request.getCookies())
                .filter(cookie -> cookieName.equals(cookie.getName()))
                .map(Cookie::getValue)
                .findFirst()
                .orElse(null);
    }
}
