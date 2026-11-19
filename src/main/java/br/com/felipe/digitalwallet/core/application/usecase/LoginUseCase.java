package br.com.felipe.digitalwallet.core.application.usecase;

import br.com.felipe.digitalwallet.core.application.command.LoginCommand;

public interface LoginUseCase {

    String execute(LoginCommand command);
}