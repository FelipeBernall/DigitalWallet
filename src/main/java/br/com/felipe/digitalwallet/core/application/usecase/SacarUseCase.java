package br.com.felipe.digitalwallet.core.application.usecase;

import br.com.felipe.digitalwallet.core.application.command.MovimentarSaldoCommand;
import java.math.BigDecimal;

public interface SacarUseCase {

    BigDecimal execute(MovimentarSaldoCommand command);
}