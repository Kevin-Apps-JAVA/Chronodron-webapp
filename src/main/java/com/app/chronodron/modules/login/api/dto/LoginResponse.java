package com.app.chronodron.modules.login.api.dto;

public record LoginResponse(
        String accessToken,
        String TokenType) {

}
