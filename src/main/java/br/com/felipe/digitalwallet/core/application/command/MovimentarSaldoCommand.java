package br.com.felipe.digitalwallet.core.application.command;

import java.math.BigDecimal;

public record MovimentarSaldoCommand(
        Long usuarioId,
        BigDecimal valor
) {}