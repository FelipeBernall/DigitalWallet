package br.com.felipe.digitalwallet.infrastructure.persistence.repository;

import br.com.felipe.digitalwallet.infrastructure.persistence.entity.   ContaJpaEntity;
import jakarta.persistence.LockModeType;
import java.util.Optional;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

public interface ContaJpaRepository extends JpaRepository<ContaJpaEntity, Long> {
    Optional<ContaJpaEntity> findByUsuarioId(Long usuarioId);
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select c from ContaJpaEntity c where c.id = :id")
    Optional<ContaJpaEntity> findByIdForUpdate(@Param("id") Long id);
}
