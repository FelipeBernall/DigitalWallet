package br.com.felipe.digitalwallet.core.application.service;

import br.com.felipe.digitalwallet.core.application.command.MovimentarSaldoCommand;
import br.com.felipe.digitalwallet.core.application.port.out.ContaRepository;
import br.com.felipe.digitalwallet.core.application.port.out.TransacaoRepository;
import br.com.felipe.digitalwallet.core.application.usecase.DepositarUseCase;
import br.com.felipe.digitalwallet.core.domain.entity.Conta;
import br.com.felipe.digitalwallet.core.domain.entity.Transacao;
import br.com.felipe.digitalwallet.core.domain.exception.ContaNaoEncontradaException;

import java.math.BigDecimal;

public class DepositarService implements DepositarUseCase {

    private final ContaRepository contaRepository;
    private final TransacaoRepository transacaoRepository;

    public DepositarService(
            ContaRepository contaRepository,
            TransacaoRepository transacaoRepository
    ) {
        this.contaRepository = contaRepository;
        this.transacaoRepository = transacaoRepository;
    }

    @Override
    public BigDecimal execute(MovimentarSaldoCommand command) {

        BigDecimal valor = Conta.validarValor(command.valor());

        Conta conta = contaRepository.findByUsuarioId(command.usuarioId())
                .orElseThrow(ContaNaoEncontradaException::new);

        Conta contaBloqueada = contaRepository.findByIdForUpdate(conta.getId())
                .orElseThrow(ContaNaoEncontradaException::new);

        contaBloqueada.depositar(valor);

        contaRepository.save(contaBloqueada);

        transacaoRepository.save(
                Transacao.deposito(contaBloqueada.getId(), valor)
        );

        return contaBloqueada.getSaldo();
    }
}