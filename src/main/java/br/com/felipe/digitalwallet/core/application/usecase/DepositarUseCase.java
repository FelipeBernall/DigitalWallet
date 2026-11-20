package br.com.felipe.digitalwallet.core.application.usecase;

import br.com.felipe.digitalwallet.core.application.command.MovimentarSaldoCommand;
import java.math.BigDecimal;

public interface DepositarUseCase {

    BigDecimal execute(MovimentarSaldoCommand command);
}