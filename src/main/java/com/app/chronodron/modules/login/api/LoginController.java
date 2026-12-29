package com.app.chronodron.modules.login.api;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.chronodron.modules.login.api.dto.LoginRequest;
import com.app.chronodron.modules.login.api.dto.LoginResponse;
import com.app.chronodron.modules.login.application.LoginService;

import jakarta.validation.Valid;

import org.springframework.security.core.AuthenticationException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/auth")
public class LoginController {

    private final LoginService loginService;

    public LoginController(LoginService loginService) {
        this.loginService = loginService;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> postMethodName(@Valid @RequestBody LoginRequest request) {
        try {
            return ResponseEntity.ok(loginService.login(request));

        } catch (AuthenticationException issue) {

            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();

        }
    }

}
