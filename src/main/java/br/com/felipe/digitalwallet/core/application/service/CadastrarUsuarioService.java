package br.com.felipe.digitalwallet.core.application.service;

import br.com.felipe.digitalwallet.core.application.port.out.SenhaHasher;
import br.com.felipe.digitalwallet.core.application.port.out.UsuarioRepository;
import br.com.felipe.digitalwallet.core.application.comand.CadastrarUsuarioCommand;
import br.com.felipe.digitalwallet.core.application.usecase.CadastrarUsuarioUseCase;
import br.com.felipe.digitalwallet.core.domain.entity.Usuario;

import java.time.LocalDate;
import java.util.Locale;

public class CadastrarUsuarioService implements CadastrarUsuarioUseCase {

    private final UsuarioRepository repository;
    private final SenhaHasher senhaHasher;

    public CadastrarUsuarioService(
            UsuarioRepository repository,
            SenhaHasher senhaHasher
    ) {
        this.repository = repository;
        this.senhaHasher = senhaHasher;
    }

    @Override
    public Usuario execute(CadastrarUsuarioCommand command) {

        if (command.dataNascimento()
                .isAfter(LocalDate.now().minusYears(16))) {
            throw new IllegalArgumentException(
                    "Usuario deve ter pelo menos 16 anos"
            );
        }

        String email = command.email()
                .trim()
                .toLowerCase(Locale.ROOT);

        if (repository.existsByEmail(email)) {
            throw new IllegalStateException("Email ja cadastrado");
        }

        if (repository.existsByCpf(command.cpf())) {
            throw new IllegalStateException("CPF ja cadastrado");
        }

        Usuario usuario = new Usuario(
                null,
                command.nome().trim(),
                command.cpf(),
                email,
                command.dataNascimento(),
                senhaHasher.hash(command.senha())
        );

        return repository.save(usuario);
    }
}