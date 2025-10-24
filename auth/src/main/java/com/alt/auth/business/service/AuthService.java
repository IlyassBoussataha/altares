package com.alt.auth.business.service;

import com.alt.auth.business.model.User;
import org.springframework.stereotype.Service;

@Service
public class AuthService implements IAuthService {

    private final IJwtService jwtService;

    public AuthService(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @Override
    public String createUser(User user) {
        return this.jwtService.generateToken(user.getEmail());
    }
}
