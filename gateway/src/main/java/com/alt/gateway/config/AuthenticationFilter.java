package com.alt.gateway.config;

import io.jsonwebtoken.Claims;
import java.util.List;
import java.util.function.Predicate;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.util.AntPathMatcher;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.WebFilterChain;
import reactor.core.publisher.Mono;

@Component
public class AuthenticationFilter //implements WebFilter
{

    private static final List<String> openApiEndpoints = List.of(
        "/v3/api-docs/**",
        "/swagger-ui/**",
        "/swagger-ui.html",
        "/api/v1/auth/getToken",
        "/v3/api-docs/swagger-config",
        "/auth/v3/api-docs/**",
        "/reservation/v3/api-docs/**",
        "/restaurant/v3/api-docs/**"
    );

    private final JwtUtils jwtUtils;

    public AuthenticationFilter(JwtUtils jwtUtils) {
        this.jwtUtils = jwtUtils;
    }

    //@Override
    public Mono<Void> filter(ServerWebExchange exchange, WebFilterChain chain) {

        /*ServerHttpRequest request = exchange.getRequest();
        if (isSecuredAnt.test(request)) {
            HttpHeaders headers = request.getHeaders();
            String authHeader = headers.getFirst(HttpHeaders.AUTHORIZATION);

            if (authHeader == null || !authHeader.startsWith("Bearer ")) {
                return this.onError(exchange, HttpStatus.UNAUTHORIZED);
            }

            String token = authHeader.substring(7);

            if (jwtUtils.isInvalid(token)) {
                return this.onError(exchange, HttpStatus.UNAUTHORIZED);
            }

            this.updateRequest(exchange, token);
        }

         */
        return chain.filter(exchange);
    }

    private Predicate<ServerHttpRequest> isSecuredAnt = request -> {
        AntPathMatcher matcher = new AntPathMatcher();
        String path = request.getURI().getPath();
        return openApiEndpoints.stream().noneMatch(pattern -> matcher.match(pattern, path));
    };

    private Mono<Void> onError(ServerWebExchange exchange, HttpStatus httpStatus) {
        ServerHttpResponse response = exchange.getResponse();
        response.setStatusCode(httpStatus);
        return response.setComplete();
    }

    private void updateRequest(ServerWebExchange exchange, String token) {
        Claims claims = jwtUtils.extractAllClaims(token);
        exchange.getRequest().mutate()
            .header("X-Authenticated-User", String.valueOf(claims.get("email")))
            .build();
    }
}
