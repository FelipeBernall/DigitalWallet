package br.com.felipe.digitalwallet.infrastructure.persistence.repository;

import br.com.felipe.digitalwallet.infrastructure.persistence.entity.UsuarioJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsuarioJpaRepository extends JpaRepository<UsuarioJpaEntity, Long> {

    boolean existsByEmail(String email);

    boolean existsByCpf(String cpf);

    Optional<UsuarioJpaEntity> findByEmail(String email);
}
