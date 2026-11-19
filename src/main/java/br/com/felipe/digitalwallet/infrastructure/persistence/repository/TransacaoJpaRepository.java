package br.com.felipe.digitalwallet.infrastructure.persistence.repository;

import br.com.felipe.digitalwallet.infrastructure.persistence.entity.TransacaoJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransacaoJpaRepository
        extends JpaRepository<TransacaoJpaEntity, Long> {

    List<TransacaoJpaEntity> findByContaIdOrderByCriadaEmDescIdDesc(
            Long contaId
    );
}