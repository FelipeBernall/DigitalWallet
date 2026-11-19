package br.com.felipe.digitalwallet.core.application.usecase;

import br.com.felipe.digitalwallet.core.application.command.CadastrarUsuarioCommand;
import br.com.felipe.digitalwallet.core.domain.entity.Usuario;

public interface CadastrarUsuarioUseCase {

    public Usuario execute(CadastrarUsuarioCommand command);
}
