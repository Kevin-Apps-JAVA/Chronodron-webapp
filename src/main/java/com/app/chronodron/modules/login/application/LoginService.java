package com.app.chronodron.modules.login.application;

import com.app.chronodron.core.security.UserPrincipal;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import com.app.chronodron.core.security.JwtService;
import com.app.chronodron.modules.login.api.dto.LoginRequest;
import com.app.chronodron.modules.login.api.dto.LoginResponse;
import com.app.chronodron.shared.Users.utils.CpfMasker;

import io.jsonwebtoken.JwtException;

import org.springframework.security.core.AuthenticationException;

import java.time.Instant;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class LoginService {

    private static final Logger log = LoggerFactory.getLogger(LoginService.class);

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public LoginService(AuthenticationManager authenticationManager, JwtService jwtService) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    public LoginResponse login(LoginRequest request) {
        log.info(
                "event:login_validation_attempt cpf:{} ocurredAt:{}",
                CpfMasker.mask(request.cpf()),
                Instant.now());
        try {
            Authentication result = authenticationManager
                    .authenticate(new UsernamePasswordAuthenticationToken(
                            request.cpf(),
                            request.password()));
            UserPrincipal principal = (UserPrincipal) result.getPrincipal();
            log.info(
                    "event:login_validation_success userid:{} ocurredAt:{}",
                    principal.getId(),
                    Instant.now());
            String token;
            log.info(
                    "event:jwt_creation_attempt userId:{} ocurredAt:{}",
                    principal.getId(),
                    Instant.now());
            try {
                token = jwtService.generateToken(principal);
                log.info(
                        "event:jwt_creation_success userId:{} ocurredAt:{}",
                        principal.getId(),
                        Instant.now());
            } catch (JwtException | IllegalArgumentException issue) {
                log.error(
                        "event:jwt_creation_failure userId:{} cause:{} ocurredAt:{}",
                        principal.getId(),
                        issue.getClass().getSimpleName(),
                        Instant.now());
                throw issue;

            }
            return new LoginResponse(token, "Bearer");

        } catch (AuthenticationException issue) {
            log.warn(
                    "event:login_validation_failure cpf:{} cause:{} ocurredAt:{}",
                    CpfMasker.mask(request.cpf()),
                    issue.getClass().getSimpleName(),
                    Instant.now());
            throw issue;

        }

    }

}
