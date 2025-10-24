package com.alt.gateway.config;

import java.util.List;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.ReactiveAuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import reactor.core.publisher.Mono;

@Configuration
public class JwtReactiveAuthenticationManager implements ReactiveAuthenticationManager {

    private final JwtUtils jwtUtils;

    public JwtReactiveAuthenticationManager(JwtUtils jwtUtils) {
        this.jwtUtils = jwtUtils;
    }

    @Override
    public Mono<Authentication> authenticate(Authentication authentication) {
        String token = authentication.getCredentials().toString();
        if (jwtUtils.isInvalid(token)) {
            return Mono.error(new BadCredentialsException("Invalid JWT token"));
        }

        String email = String.valueOf(jwtUtils.extractAllClaims(token).get("email"));
        return Mono.just(new UsernamePasswordAuthenticationToken(email, null, List.of()));
    }
}
