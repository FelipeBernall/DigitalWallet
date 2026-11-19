package br.com.felipe.digitalwallet.core.application.command;

import java.time.LocalDate;

public record CadastrarUsuarioCommand(
        String nome,
        String cpf,
        String email,
        LocalDate dataNascimento,
        String senha
) {}
