package br.com.felipe.digitalwallet.core.application.service;

import br.com.felipe.digitalwallet.core.application.port.out.ContaRepository;
import br.com.felipe.digitalwallet.core.application.port.out.SenhaHasher;
import br.com.felipe.digitalwallet.core.application.port.out.UsuarioRepository;
import br.com.felipe.digitalwallet.core.application.command.CadastrarUsuarioCommand;
import br.com.felipe.digitalwallet.core.application.usecase.CadastrarUsuarioUseCase;
import br.com.felipe.digitalwallet.core.domain.entity.Conta;
import br.com.felipe.digitalwallet.core.domain.entity.Usuario;
import br.com.felipe.digitalwallet.core.domain.exception.ConflitoException;
import br.com.felipe.digitalwallet.core.domain.exception.RegraNegocioException;

import java.time.LocalDate;
import java.util.Locale;

public class CadastrarUsuarioService implements CadastrarUsuarioUseCase {

    private final UsuarioRepository repository;
    private final ContaRepository contaRepository;
    private final SenhaHasher senhaHasher;

    public CadastrarUsuarioService(
            UsuarioRepository repository,
            ContaRepository contas,
            SenhaHasher senhaHasher
    ) {
        this.repository = repository;
        this.contaRepository = contas;
        this.senhaHasher = senhaHasher;
    }

    @Override
    public Usuario execute(CadastrarUsuarioCommand command) {

        if (command.dataNascimento()
                .isAfter(LocalDate.now().minusYears(16))) {
            throw new RegraNegocioException(
                    "Usuario deve ter pelo menos 16 anos"
            );
        }

        String email = command.email()
                .trim()
                .toLowerCase(Locale.ROOT);

        if (repository.existsByEmail(email)) {
            throw new ConflitoException("Email ja cadastrado");
        }

        if (repository.existsByCpf(command.cpf())) {
            throw new ConflitoException("CPF ja cadastrado");
        }

        Usuario usuario = new Usuario(
                null,
                command.nome().trim(),
                command.cpf(),
                email,
                command.dataNascimento(),
                senhaHasher.hash(command.senha())
        );

        Usuario usuarioSalvo = repository.save(usuario);

        contaRepository.save(Conta.nova(usuarioSalvo.getId()));

        return usuarioSalvo;
    }
}