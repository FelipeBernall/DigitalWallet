package br.com.felipe.digitalwallet.core.application.command;

import java.math.BigDecimal;

public record TransferirCommand(
        Long usuarioId,
        Long contaDestinoId,
        BigDecimal valor
) {}