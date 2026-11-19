package br.com.felipe.digitalwallet.core.application.service;

import br.com.felipe.digitalwallet.core.application.command.LoginCommand;
import br.com.felipe.digitalwallet.core.application.port.out.SenhaHasher;
import br.com.felipe.digitalwallet.core.application.port.out.TokenIssuer;
import br.com.felipe.digitalwallet.core.application.port.out.UsuarioRepository;
import br.com.felipe.digitalwallet.core.application.usecase.LoginUseCase;
import br.com.felipe.digitalwallet.core.domain.entity.Usuario;
import br.com.felipe.digitalwallet.core.domain.exception.CredenciaisInvalidasException;

import java.util.Locale;

public class LoginService implements LoginUseCase {

    private final UsuarioRepository usuarioRepository;
    private final SenhaHasher senhaHasher;
    private final TokenIssuer tokenIssuer;

    public LoginService(
            UsuarioRepository usuarioRepository,
            SenhaHasher senhaHasher,
            TokenIssuer tokenIssuer
    ) {
        this.usuarioRepository = usuarioRepository;
        this.senhaHasher = senhaHasher;
        this.tokenIssuer = tokenIssuer;
    }

    @Override
    public String execute(LoginCommand command) {

        String email = command.email()
                .trim()
                .toLowerCase(Locale.ROOT);

        Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(CredenciaisInvalidasException::new);

        if (!senhaHasher.matches(command.senha(), usuario.getSenhaHash())) {
            throw new CredenciaisInvalidasException();
        }

        return tokenIssuer.gerar(usuario);
    }
}