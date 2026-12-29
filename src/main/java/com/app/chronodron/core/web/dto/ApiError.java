package com.app.chronodron.core.web.dto;

public record ApiError(
        String code,
        int messageId) {

}
