package br.com.felipe.digitalwallet.infrastructure.presentation.controller;

import br.com.felipe.digitalwallet.core.application.command.MovimentarSaldoCommand;
import br.com.felipe.digitalwallet.core.application.usecase.ConsultarSaldoUseCase;
import br.com.felipe.digitalwallet.core.application.usecase.DepositarUseCase;
import br.com.felipe.digitalwallet.core.application.usecase.SacarUseCase;
import br.com.felipe.digitalwallet.infrastructure.presentation.dto.request.MovimentacaoRequest;
import br.com.felipe.digitalwallet.infrastructure.presentation.dto.response.SaldoResponse;

import jakarta.validation.Valid;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/contas")
public class ContaController {

    private final ConsultarSaldoUseCase consultarSaldoUseCase;
    private final DepositarUseCase depositarUseCase;
    private final SacarUseCase sacarUseCase;

    public ContaController(
            ConsultarSaldoUseCase consultarSaldoUseCase,
            DepositarUseCase depositarUseCase,
            SacarUseCase sacarUseCase
    ) {
        this.consultarSaldoUseCase = consultarSaldoUseCase;
        this.depositarUseCase = depositarUseCase;
        this.sacarUseCase = sacarUseCase;
    }

    @GetMapping("/saldo")
    public SaldoResponse consultarSaldo(
            @AuthenticationPrincipal Jwt jwt
    ) {
        Long usuarioId = Long.valueOf(jwt.getSubject());

        return new SaldoResponse(
                consultarSaldoUseCase.execute(usuarioId)
        );
    }

    @PostMapping("/depositos")
    public SaldoResponse depositar(
            @AuthenticationPrincipal Jwt jwt,
            @Valid @RequestBody MovimentacaoRequest request
    ) {
        Long usuarioId = Long.valueOf(jwt.getSubject());

        var command = new MovimentarSaldoCommand(
                usuarioId,
                request.valor()
        );

        return new SaldoResponse(
                depositarUseCase.execute(command)
        );
    }

    @PostMapping("/saques")
    public SaldoResponse sacar(
            @AuthenticationPrincipal Jwt jwt,
            @Valid @RequestBody MovimentacaoRequest request
    ) {
        Long usuarioId = Long.valueOf(jwt.getSubject());

        var command = new MovimentarSaldoCommand(
                usuarioId,
                request.valor()
        );

        return new SaldoResponse(
                sacarUseCase.execute(command)
        );
    }
}