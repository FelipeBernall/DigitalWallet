package br.com.felipe.digitalwallet.core.application.comand;

import java.time.LocalDate;

public record CadastrarUsuarioCommand(
        String nome,
        String cpf,
        String email,
        LocalDate dataNascimento,
        String senha
) {}
