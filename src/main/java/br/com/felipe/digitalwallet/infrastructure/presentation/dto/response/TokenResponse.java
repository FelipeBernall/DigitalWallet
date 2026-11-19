package br.com.felipe.digitalwallet.infrastructure.presentation.dto.response;

public record TokenResponse(
        String accessToken,
        String tokenType
) {}