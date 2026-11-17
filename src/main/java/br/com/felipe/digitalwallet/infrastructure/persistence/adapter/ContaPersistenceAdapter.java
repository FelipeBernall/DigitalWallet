package br.com.felipe.digitalwallet.infrastructure.persistence.adapter;

import br.com.felipe.digitalwallet.core.application.port.out.ContaRepository;
import br.com.felipe.digitalwallet.core.domain.entity.Conta;
import br.com.felipe.digitalwallet.infrastructure.persistence.mapper.ContaPersistenceMapper;
import br.com.felipe.digitalwallet.infrastructure.persistence.repository.ContaJpaRepository;
import java.util.Optional;
import org.springframework.stereotype.Repository;

@Repository
public class ContaPersistenceAdapter implements ContaRepository {
    private final ContaJpaRepository repository;
    private final ContaPersistenceMapper mapper;
    public ContaPersistenceAdapter(ContaJpaRepository repository, ContaPersistenceMapper mapper) {
        this.repository = repository; this.mapper = mapper;
    }
    @Override public Conta save(Conta conta) {
        return mapper.toDomain(repository.save(mapper.toJpaEntity(conta)));
    }
    @Override public Optional<Conta> findByUsuarioId(Long usuarioId) {
        return repository.findByUsuarioId(usuarioId).map(mapper::toDomain);
    }
    @Override public Optional<Conta> findByIdForUpdate(Long id) {
        return repository.findByIdForUpdate(id).map(mapper::toDomain);
    }
}
