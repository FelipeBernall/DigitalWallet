package br.com.felipe.digitalwallet.core.domain.entity;

import br.com.felipe.digitalwallet.core.domain.enums.TipoTransacao;
import br.com.felipe.digitalwallet.core.domain.exception.RegraNegocioException;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Getter
public class Transacao {

    private final Long id;
    private final Long contaId;
    private final Long contaRelacionadaId;
    private final UUID operacaoId;
    private final TipoTransacao tipo;
    private final BigDecimal valor;
    private final Instant criadaEm;

    public Transacao(
            Long id,
            Long contaId,
            Long contaRelacionadaId,
            UUID operacaoId,
            TipoTransacao tipo,
            BigDecimal valor,
            Instant criadaEm
    ) {
        if (contaId == null || operacaoId == null
                || tipo == null || criadaEm == null) {
            throw new RegraNegocioException("Transacao invalida");
        }

        boolean transferencia = tipo == TipoTransacao.TRANSFERENCIA_ENTRADA
                || tipo == TipoTransacao.TRANSFERENCIA_SAIDA;

        if (transferencia) {
            if (contaRelacionadaId == null || contaId.equals(contaRelacionadaId)) {
                throw new RegraNegocioException("Conta relacionada invalida");
            }
        } else if (contaRelacionadaId != null) {
            throw new RegraNegocioException("Transacao nao permite conta relacionada");
        }

        this.id = id;
        this.contaId = contaId;
        this.contaRelacionadaId = contaRelacionadaId;
        this.operacaoId = operacaoId;
        this.tipo = tipo;
        this.valor = Conta.validarValor(valor);
        this.criadaEm = criadaEm;
    }

    public static Transacao deposito(Long contaId, BigDecimal valor) {
        return new Transacao(null, contaId, null, UUID.randomUUID(),
                TipoTransacao.DEPOSITO, valor, Instant.now());
    }

    public static Transacao saque(Long contaId, BigDecimal valor) {
        return new Transacao(null, contaId, null, UUID.randomUUID(),
                TipoTransacao.SAQUE, valor, Instant.now());
    }

    public static Transacao transferenciaSaida(
            Long origemId, Long destinoId, BigDecimal valor, UUID operacaoId
    ) {
        return new Transacao(null, origemId, destinoId, operacaoId,
                TipoTransacao.TRANSFERENCIA_SAIDA, valor, Instant.now());
    }

    public static Transacao transferenciaEntrada(
            Long destinoId, Long origemId, BigDecimal valor, UUID operacaoId
    ) {
        return new Transacao(null, destinoId, origemId, operacaoId,
                TipoTransacao.TRANSFERENCIA_ENTRADA, valor, Instant.now());
    }
}