package br.com.felipe.digitalwallet.core.application.port.out;

import br.com.felipe.digitalwallet.core.domain.entity.Usuario;

public interface UsuarioRepository {

    Usuario save(Usuario usuario);

    boolean existsByEmail(String email);

    boolean existsByCpf(String cpf);
}
