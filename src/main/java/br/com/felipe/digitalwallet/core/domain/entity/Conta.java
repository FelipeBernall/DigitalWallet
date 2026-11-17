package br.com.felipe.digitalwallet.core.domain.entity;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Instant;

import br.com.felipe.digitalwallet.core.domain.exception.RegraNegocioException;
import lombok.Getter;

@Getter
public class Conta {
    private final Long id;
    private final Long usuarioId;
    private BigDecimal saldo;
    private final Instant criadaEm;

    public Conta(Long id, Long usuarioId, BigDecimal saldo, Instant criadaEm) {
        if (usuarioId == null)
            throw new RegraNegocioException("Usuario obrigatorio");

        if (saldo == null || saldo.signum() < 0)
            throw new RegraNegocioException("Saldo invalido");

        this.id = id;
        this.usuarioId = usuarioId;
        this.saldo = saldo.setScale(2, RoundingMode.UNNECESSARY);
        this.criadaEm = criadaEm;
    }

    public static Conta nova(Long usuarioId) {
        return new Conta(null, usuarioId, new BigDecimal("0.00"), Instant.now());
    }

    public void depositar(BigDecimal valor) {
        this.saldo = this.saldo.add(validarValor(valor));
    }

    public void sacar(BigDecimal valor) {
        valor = validarValor(valor);
        if (saldo.compareTo(valor) < 0) throw new RegraNegocioException("Saldo insuficiente");
        this.saldo = this.saldo.subtract(valor);
    }

    public static BigDecimal validarValor(BigDecimal valor) {
        if (valor == null || valor.signum() <= 0) {
            throw new RegraNegocioException("O valor precisa ser maior que zero");
        }
        try {
            return valor.setScale(2, RoundingMode.UNNECESSARY);
        } catch (ArithmeticException ex) {
            throw new RegraNegocioException("Use no maximo duas casas decimais");
        }
    }
}
