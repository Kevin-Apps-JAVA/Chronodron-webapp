package com.app.chronodron.modules.login.api;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.chronodron.core.web.dto.ApiError;
import com.app.chronodron.modules.login.api.dto.LoginRequest;
import com.app.chronodron.modules.login.api.dto.LoginResponse;
import com.app.chronodron.modules.login.application.LoginService;
import com.app.chronodron.shared.Users.utils.CpfMasker;

import jakarta.validation.Valid;

import org.springframework.security.core.AuthenticationException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.time.Instant;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
@RequestMapping("/auth")
public class LoginController {

    private static final Logger log = LoggerFactory.getLogger(LoginController.class);

    private final LoginService loginService;

    public LoginController(LoginService loginService) {
        this.loginService = loginService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> postMethodName(@Valid @RequestBody LoginRequest request) {
        log.info("event:login_attempt cpf={} ocurredAt={}", CpfMasker.mask(request.cpf()), Instant.now());
        try {
            LoginResponse response = loginService.login(request);
            log.info("event:login_success cpf={} ocurredAt={}", CpfMasker.mask(request.cpf()), Instant.now());
            return ResponseEntity.ok(response);

        } catch (AuthenticationException issue) {
            log.warn("event:login_failure cpf={} ocurredAt={} cause={}",
                    CpfMasker.mask(request.cpf()),
                    Instant.now(),
                    issue.getClass().getSimpleName());
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new ApiError("INVALID_CREDENTIALS", 201));

        }
    }

}
