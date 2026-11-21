package br.com.felipe.digitalwallet.core.application.usecase;

import br.com.felipe.digitalwallet.core.domain.entity.Transacao;
import java.util.List;

public interface ConsultarExtratoUseCase {

    List<Transacao> execute(Long usuarioId);
}