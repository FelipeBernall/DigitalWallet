package br.com.felipe.digitalwallet.infrastructure.presentation.dto.request;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public record CadastrarUsuarioRequest(

        @NotBlank String nome,

        @NotBlank
        @Pattern(regexp = "\\d{11}")
        String cpf,

        @NotBlank
        @Email
        String email,

        @NotNull
        @Past
        LocalDate dataNascimento,

        @NotBlank
        @Size(min = 8)
        String senha
) {}