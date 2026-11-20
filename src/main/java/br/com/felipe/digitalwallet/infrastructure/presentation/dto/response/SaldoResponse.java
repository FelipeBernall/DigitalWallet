package br.com.felipe.digitalwallet.infrastructure.presentation.dto.response;

import java.math.BigDecimal;

public record SaldoResponse(
        BigDecimal saldo
) {}