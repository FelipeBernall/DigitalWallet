package br.com.felipe.digitalwallet.core.application.port.out;

import br.com.felipe.digitalwallet.core.domain.entity.Usuario;

public interface TokenIssuer {

    String gerar(Usuario usuario);
}