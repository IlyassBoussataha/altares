package com.alt.auth.business.service;

public interface IJwtService {
    String generateToken(String email);
}
