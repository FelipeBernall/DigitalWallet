package br.com.felipe.digitalwallet.core.application.usecase;

import br.com.felipe.digitalwallet.core.application.command.TransferirCommand;
import java.math.BigDecimal;

public interface TransferirUseCase {

    BigDecimal execute(TransferirCommand command);
}