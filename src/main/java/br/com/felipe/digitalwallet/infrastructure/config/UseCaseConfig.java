package br.com.felipe.digitalwallet.infrastructure.config;

import br.com.felipe.digitalwallet.core.application.port.out.ContaRepository;
import br.com.felipe.digitalwallet.core.application.port.out.SenhaHasher;
import br.com.felipe.digitalwallet.core.application.port.out.TokenIssuer;
import br.com.felipe.digitalwallet.core.application.port.out.UsuarioRepository;
import br.com.felipe.digitalwallet.core.application.service.CadastrarUsuarioService;
import br.com.felipe.digitalwallet.core.application.service.LoginService;
import br.com.felipe.digitalwallet.core.application.usecase.CadastrarUsuarioUseCase;
import br.com.felipe.digitalwallet.core.application.usecase.LoginUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.support.TransactionTemplate;

@Configuration
public class UseCaseConfig {

    @Bean
    public CadastrarUsuarioUseCase cadastrarUsuarioUseCase(
            UsuarioRepository usuarioRepository,
            ContaRepository contaRepository,
            SenhaHasher senhaHasher,
            PlatformTransactionManager manager
    ) {
        var service = new CadastrarUsuarioService(
                usuarioRepository,
                contaRepository,
                senhaHasher
        );

        var transaction = new TransactionTemplate(manager);

        return command -> transaction.execute(
                status -> service.execute(command)
        );
    }

    @Bean
    public LoginUseCase loginUseCase(
            UsuarioRepository usuarioRepository,
            SenhaHasher senhaHasher,
            TokenIssuer tokenIssuer
    ) {
        return new LoginService(usuarioRepository, senhaHasher, tokenIssuer);
    }
}