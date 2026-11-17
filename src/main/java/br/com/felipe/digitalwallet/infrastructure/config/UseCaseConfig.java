package br.com.felipe.digitalwallet.infrastructure.config;

import br.com.felipe.digitalwallet.core.application.port.out.SenhaHasher;
import br.com.felipe.digitalwallet.core.application.port.out.UsuarioRepository;
import br.com.felipe.digitalwallet.core.application.service.CadastrarUsuarioService;
import br.com.felipe.digitalwallet.core.application.usecase.CadastrarUsuarioUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UseCaseConfig {

    @Bean
    public CadastrarUsuarioUseCase cadastrarUsuarioUseCase(
            UsuarioRepository repository,
            SenhaHasher senhaHasher
    ) {
        return new CadastrarUsuarioService(repository, senhaHasher);
    }
}