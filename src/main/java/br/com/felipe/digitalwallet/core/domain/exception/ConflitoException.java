package br.com.felipe.digitalwallet.core.domain.exception;

public class ConflitoException extends RuntimeException {
    public ConflitoException(String mensagem) { super(mensagem); }
}
