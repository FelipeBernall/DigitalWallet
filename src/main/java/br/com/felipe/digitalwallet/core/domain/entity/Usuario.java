package br.com.felipe.digitalwallet.core.domain.entity;

import lombok.Getter;
import java.time.LocalDate;

@Getter
public class Usuario {

    private Long id;
    private String nome;
    private String cpf;
    private String email;
    private LocalDate dataNascimento;
    private String senhaHash;

    public Usuario(
            Long id,
            String nome,
            String cpf,
            String email,
            LocalDate dataNascimento,
            String senhaHash
    ) {
        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
        this.email = email;
        this.dataNascimento = dataNascimento;
        this.senhaHash = senhaHash;
    }
}