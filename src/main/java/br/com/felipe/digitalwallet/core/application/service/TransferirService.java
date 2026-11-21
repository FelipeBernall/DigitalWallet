package br.com.felipe.digitalwallet.core.application.service;

import br.com.felipe.digitalwallet.core.application.command.TransferirCommand;
import br.com.felipe.digitalwallet.core.application.port.out.ContaRepository;
import br.com.felipe.digitalwallet.core.application.port.out.TransacaoRepository;
import br.com.felipe.digitalwallet.core.application.usecase.TransferirUseCase;
import br.com.felipe.digitalwallet.core.domain.entity.Conta;
import br.com.felipe.digitalwallet.core.domain.entity.Transacao;
import br.com.felipe.digitalwallet.core.domain.exception.ContaNaoEncontradaException;
import br.com.felipe.digitalwallet.core.domain.exception.RegraNegocioException;

import java.math.BigDecimal;
import java.util.UUID;

public class TransferirService implements TransferirUseCase {

    private final ContaRepository contaRepository;
    private final TransacaoRepository transacaoRepository;

    public TransferirService(
            ContaRepository contaRepository,
            TransacaoRepository transacaoRepository
    ) {
        this.contaRepository = contaRepository;
        this.transacaoRepository = transacaoRepository;
    }

    @Override
    public BigDecimal execute(TransferirCommand command) {

        BigDecimal valor = Conta.validarValor(command.valor());

        Conta origem = contaRepository.findByUsuarioId(command.usuarioId())
                .orElseThrow(ContaNaoEncontradaException::new);

        Long origemId = origem.getId();
        Long destinoId = command.contaDestinoId();

        if (destinoId == null || origemId.equals(destinoId)) {
            throw new RegraNegocioException("Conta de destino invalida");
        }

        // Bloqueia as contas sempre na mesma ordem
        Long primeiroId = Math.min(origemId, destinoId);
        Long segundoId = Math.max(origemId, destinoId);

        Conta primeira = contaRepository.findByIdForUpdate(primeiroId)
                .orElseThrow(ContaNaoEncontradaException::new);

        Conta segunda = contaRepository.findByIdForUpdate(segundoId)
                .orElseThrow(ContaNaoEncontradaException::new);

        Conta contaOrigem = origemId.equals(primeiroId) ? primeira : segunda;
        Conta contaDestino = destinoId.equals(primeiroId) ? primeira : segunda;

        contaOrigem.sacar(valor);
        contaDestino.depositar(valor);

        contaRepository.save(contaOrigem);
        contaRepository.save(contaDestino);

        UUID operacaoId = UUID.randomUUID();

        transacaoRepository.save(
                Transacao.transferenciaSaida(
                        origemId, destinoId, valor, operacaoId
                )
        );

        transacaoRepository.save(
                Transacao.transferenciaEntrada(
                        destinoId, origemId, valor, operacaoId
                )
        );

        return contaOrigem.getSaldo();
    }
}