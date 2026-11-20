package br.com.felipe.digitalwallet.core.application.service;

import br.com.felipe.digitalwallet.core.application.port.out.ContaRepository;
import br.com.felipe.digitalwallet.core.application.usecase.ConsultarSaldoUseCase;
import br.com.felipe.digitalwallet.core.domain.exception.ContaNaoEncontradaException;

import java.math.BigDecimal;

public class ConsultarSaldoService implements ConsultarSaldoUseCase {

    private final ContaRepository contaRepository;

    public ConsultarSaldoService(ContaRepository contaRepository) {
        this.contaRepository = contaRepository;
    }

    @Override
    public BigDecimal execute(Long usuarioId) {
        return contaRepository.findByUsuarioId(usuarioId)
                .orElseThrow(ContaNaoEncontradaException::new)
                .getSaldo();
    }
}