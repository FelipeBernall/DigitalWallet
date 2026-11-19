package br.com.felipe.digitalwallet.core.application.port.out;

public interface SenhaHasher {

    String hash(String senha);

    boolean matches(String senha, String senhaHash);
}
