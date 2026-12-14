package com.bigtech.order.infrastructure.security;

import java.util.Optional;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

/**
 * Checks Bearer tokens with user-service, the single source of truth for authentication.
 * Any failure (invalid token, user-service unreachable) yields an empty result, so the
 * request stays unauthenticated and receives 401.
 */
@Component
public class UserServiceTokenVerifier {

    private final RestClient restClient;

    public UserServiceTokenVerifier(@Value("${app.user-service.url}") String userServiceUrl) {
        this.restClient = RestClient.builder().baseUrl(userServiceUrl).build();
    }

    public Optional<Long> verify(String rawToken) {
        try {
            TokenValidation body = restClient.get()
                    .uri("/api/auth/validate")
                    .header(HttpHeaders.AUTHORIZATION, "Bearer " + rawToken)
                    .retrieve()
                    .body(TokenValidation.class);
            return Optional.ofNullable(body).map(TokenValidation::userId);
        } catch (RestClientException e) {
            return Optional.empty();
        }
    }

    private record TokenValidation(Long userId) {
    }
}
