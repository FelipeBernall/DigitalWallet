package br.com.felipe.digitalwallet.core.application.usecase;

import java.math.BigDecimal;

public interface ConsultarSaldoUseCase {

    BigDecimal execute(Long usuarioId);
}