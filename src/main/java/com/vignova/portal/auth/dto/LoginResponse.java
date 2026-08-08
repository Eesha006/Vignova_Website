package com.vignova.portal.auth.dto;

public record LoginResponse(String accessToken, String refreshToken, String name, String role) {
}
