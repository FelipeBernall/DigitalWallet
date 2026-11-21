package br.com.felipe.digitalwallet.infrastructure.presentation.dto.response;

import br.com.felipe.digitalwallet.core.domain.enums.TipoTransacao;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record TransacaoResponse(
        Long id,
        UUID operacaoId,
        TipoTransacao tipo,
        Long contaRelacionadaId,
        BigDecimal valor,
        Instant criadaEm
) {}