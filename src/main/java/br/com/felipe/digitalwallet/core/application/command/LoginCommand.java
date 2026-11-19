package br.com.felipe.digitalwallet.core.application.command;

public record LoginCommand(
        String email,
        String senha
) {}