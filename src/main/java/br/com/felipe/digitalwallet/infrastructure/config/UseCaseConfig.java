package br.com.felipe.digitalwallet.infrastructure.config;

import br.com.felipe.digitalwallet.core.application.port.out.*;
import br.com.felipe.digitalwallet.core.application.service.*;
import br.com.felipe.digitalwallet.core.application.usecase.*;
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

    @Bean
    public ConsultarSaldoUseCase consultarSaldoUseCase(
            ContaRepository contaRepository
    ) {
        return new ConsultarSaldoService(contaRepository);
    }

    @Bean
    public DepositarUseCase depositarUseCase(
            ContaRepository contaRepository,
            TransacaoRepository transacaoRepository,
            PlatformTransactionManager manager
    ) {
        var service = new DepositarService(contaRepository, transacaoRepository);
        var transaction = new TransactionTemplate(manager);

        return command -> transaction.execute(
                status -> service.execute(command)
        );
    }

    @Bean
    public SacarUseCase sacarUseCase(
            ContaRepository contaRepository,
            TransacaoRepository transacaoRepository,
            PlatformTransactionManager manager
    ) {
        var service = new SacarService(contaRepository, transacaoRepository);
        var transaction = new TransactionTemplate(manager);

        return command -> transaction.execute(
                status -> service.execute(command)
        );
    }

    @Bean
    public TransferirUseCase transferirUseCase(
            ContaRepository contaRepository,
            TransacaoRepository transacaoRepository,
            PlatformTransactionManager manager
    ) {
        var service = new TransferirService(
                contaRepository,
                transacaoRepository
        );

        var transaction = new TransactionTemplate(manager);

        return command -> transaction.execute(
                status -> service.execute(command)
        );
    }

    @Bean
    public ConsultarExtratoUseCase consultarExtratoUseCase(
            ContaRepository contaRepository,
            TransacaoRepository transacaoRepository
    ) {
        return new ConsultarExtratoService(
                contaRepository,
                transacaoRepository
        );
    }
}