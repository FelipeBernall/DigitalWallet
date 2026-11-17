package br.com.felipe.digitalwallet.core.application.port.out;

import br.com.felipe.digitalwallet.core.domain.entity.Conta;
import java.util.Optional;

public interface ContaRepository {
    Conta save(Conta conta);
    Optional<Conta> findByUsuarioId(Long usuarioId);
    Optional<Conta> findByIdForUpdate(Long contaId);
}
