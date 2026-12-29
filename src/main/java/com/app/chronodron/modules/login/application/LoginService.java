package com.app.chronodron.modules.login.application;

import com.app.chronodron.core.security.UserPrincipal;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import com.app.chronodron.core.security.JwtService;
import com.app.chronodron.modules.login.api.dto.LoginRequest;
import com.app.chronodron.modules.login.api.dto.LoginResponse;

@Service
public class LoginService {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public LoginService(AuthenticationManager authenticationManager, JwtService jwtService) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    public LoginResponse login(LoginRequest request) {
        Authentication result = authenticationManager
                .authenticate(new UsernamePasswordAuthenticationToken(
                        request.cpf(),
                        request.password()));
        UserPrincipal principal = (UserPrincipal) result.getPrincipal();
        return new LoginResponse(jwtService.generateToken(principal), "Bearer");
    }

}
