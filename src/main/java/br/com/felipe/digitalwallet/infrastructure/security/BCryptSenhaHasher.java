package br.com.felipe.digitalwallet.infrastructure.security;

import br.com.felipe.digitalwallet.core.application.port.out.SenhaHasher;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class BCryptSenhaHasher implements SenhaHasher {

    private final PasswordEncoder encoder;

    public BCryptSenhaHasher(PasswordEncoder encoder) {
        this.encoder = encoder;
    }

    @Override
    public String hash(String senha) {
        return encoder.encode(senha);
    }

    @Override
    public boolean matches(String senha, String senhaHash) {
        return encoder.matches(senha, senhaHash);
    }
}