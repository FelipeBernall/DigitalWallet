package br.com.felipe.digitalwallet.core.domain.exception;

public class ContaNaoEncontradaException extends RuntimeException {

    public ContaNaoEncontradaException() {
        super("Conta nao encontrada");
    }
}