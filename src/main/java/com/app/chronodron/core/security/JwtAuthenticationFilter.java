package com.app.chronodron.core.security;

import java.io.IOException;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.app.chronodron.config.security.JwtProperties;

import io.jsonwebtoken.JwtException;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {
    private final JwtProperties properties;
    private final JwtService jwtService;
    private final UsersDetailsService users;

    public JwtAuthenticationFilter(
            JwtProperties properties, JwtService jwtService, UsersDetailsService users) {
        this.properties = properties;
        this.jwtService = jwtService;
        this.users = users;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request, HttpServletResponse response, FilterChain chain)
            throws ServletException, IOException {

        String header = request.getHeader(properties.getHeader());
        String prefix = properties.getPrefix() + " ";

        if (header == null || !header.startsWith(prefix)) {
            chain.doFilter(request, response);
            return;
        }

        try {
            String token = header.substring(prefix.length());
            String cpf = jwtService.extractCpf(token);
            UserDetails user = users.loadUserByUsername(cpf);

            if (!jwtService.isValid(token, user)) {
                response.sendError(HttpServletResponse.SC_UNAUTHORIZED);
                return;
            }

            var authentication = new UsernamePasswordAuthenticationToken(
                    user, null, user.getAuthorities());
            SecurityContextHolder.getContext().setAuthentication(authentication);
        } catch (JwtException | IllegalArgumentException | UsernameNotFoundException ex) {
            SecurityContextHolder.clearContext();
            response.sendError(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        chain.doFilter(request, response);
    }
}