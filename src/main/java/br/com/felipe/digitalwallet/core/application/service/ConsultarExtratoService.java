package br.com.felipe.digitalwallet.core.application.service;

import br.com.felipe.digitalwallet.core.application.port.out.ContaRepository;
import br.com.felipe.digitalwallet.core.application.port.out.TransacaoRepository;
import br.com.felipe.digitalwallet.core.application.usecase.ConsultarExtratoUseCase;
import br.com.felipe.digitalwallet.core.domain.entity.Conta;
import br.com.felipe.digitalwallet.core.domain.entity.Transacao;
import br.com.felipe.digitalwallet.core.domain.exception.ContaNaoEncontradaException;

import java.util.List;

public class ConsultarExtratoService implements ConsultarExtratoUseCase {

    private final ContaRepository contaRepository;
    private final TransacaoRepository transacaoRepository;

    public ConsultarExtratoService(
            ContaRepository contaRepository,
            TransacaoRepository transacaoRepository
    ) {
        this.contaRepository = contaRepository;
        this.transacaoRepository = transacaoRepository;
    }

    @Override
    public List<Transacao> execute(Long usuarioId) {

        Conta conta = contaRepository.findByUsuarioId(usuarioId)
                .orElseThrow(ContaNaoEncontradaException::new);

        return transacaoRepository.findByContaId(conta.getId());
    }
}