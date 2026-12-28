package com.app.chronodron.core.security;

import org.springframework.stereotype.Service;

import com.app.chronodron.config.security.JwtProperties;

@Service
public class JwtService {

    private final JwtProperties jwtProperties;

    public JwtService(JwtProperties jwtProperties) {
        this.jwtProperties = jwtProperties;
    }

    public void exemplo() {
        String secret = jwtProperties.getSecret();
        long expiration = jwtProperties.getExpiration();
    }

}
