package br.com.felipe.digitalwallet.infrastructure.presentation.controller;

import br.com.felipe.digitalwallet.core.application.command.MovimentarSaldoCommand;
import br.com.felipe.digitalwallet.core.application.command.TransferirCommand;
import br.com.felipe.digitalwallet.core.application.usecase.*;
import br.com.felipe.digitalwallet.infrastructure.presentation.dto.request.MovimentacaoRequest;
import br.com.felipe.digitalwallet.infrastructure.presentation.dto.request.TransferenciaRequest;
import br.com.felipe.digitalwallet.infrastructure.presentation.dto.response.SaldoResponse;
import br.com.felipe.digitalwallet.infrastructure.presentation.dto.response.TransacaoResponse;

import jakarta.validation.Valid;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contas")
public class ContaController {

    private final ConsultarSaldoUseCase consultarSaldoUseCase;
    private final DepositarUseCase depositarUseCase;
    private final SacarUseCase sacarUseCase;
    private final TransferirUseCase transferirUseCase;
    private final ConsultarExtratoUseCase consultarExtratoUseCase;

    public ContaController(
            ConsultarSaldoUseCase consultarSaldoUseCase,
            DepositarUseCase depositarUseCase,
            SacarUseCase sacarUseCase,
            TransferirUseCase transferirUseCase,
            ConsultarExtratoUseCase consultarExtratoUseCase
    ) {
        this.consultarSaldoUseCase = consultarSaldoUseCase;
        this.depositarUseCase = depositarUseCase;
        this.sacarUseCase = sacarUseCase;
        this.transferirUseCase = transferirUseCase;
        this.consultarExtratoUseCase = consultarExtratoUseCase;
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

    @PostMapping("/transferencias")
    public SaldoResponse transferir(
            @AuthenticationPrincipal Jwt jwt,
            @Valid @RequestBody TransferenciaRequest request
    ) {
        Long usuarioId = Long.valueOf(jwt.getSubject());

        var command = new TransferirCommand(
                usuarioId,
                request.contaDestinoId(),
                request.valor()
        );

        return new SaldoResponse(
                transferirUseCase.execute(command)
        );
    }

    @GetMapping("/extrato")
    public List<TransacaoResponse> consultarExtrato(
            @AuthenticationPrincipal Jwt jwt
    ) {
        Long usuarioId = Long.valueOf(jwt.getSubject());

        return consultarExtratoUseCase.execute(usuarioId)
                .stream()
                .map(transacao -> new TransacaoResponse(
                        transacao.getId(),
                        transacao.getOperacaoId(),
                        transacao.getTipo(),
                        transacao.getContaRelacionadaId(),
                        transacao.getValor(),
                        transacao.getCriadaEm()
                ))
                .toList();
    }
}