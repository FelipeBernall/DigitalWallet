package br.com.felipe.digitalwallet.core.application.usecase;

import br.com.felipe.digitalwallet.core.application.comand.CadastrarUsuarioCommand;
import br.com.felipe.digitalwallet.core.domain.entity.Usuario;

public interface CadastrarUsuarioUseCase {

    public Usuario execute(CadastrarUsuarioCommand command);
}
