package br.com.felipe.digitalwallet.infrastructure.presentation.dto.response;

public record UsuarioResponse(
        Long id,
        String nome,
        String email
) {}