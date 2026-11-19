package br.com.felipe.digitalwallet.infrastructure.persistence.adapter;

import br.com.felipe.digitalwallet.core.application.port.out.TransacaoRepository;
import br.com.felipe.digitalwallet.core.domain.entity.Transacao;
import br.com.felipe.digitalwallet.infrastructure.persistence.mapper.TransacaoPersistenceMapper;
import br.com.felipe.digitalwallet.infrastructure.persistence.repository.TransacaoJpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class TransacaoPersistenceAdapter implements TransacaoRepository {

    private final TransacaoJpaRepository repository;
    private final TransacaoPersistenceMapper mapper;

    public TransacaoPersistenceAdapter(
            TransacaoJpaRepository repository,
            TransacaoPersistenceMapper mapper
    ) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public Transacao save(Transacao transacao) {
        return mapper.toDomain(
                repository.save(mapper.toJpaEntity(transacao))
        );
    }

    @Override
    public List<Transacao> findByContaId(Long contaId) {
        return repository.findByContaIdOrderByCriadaEmDescIdDesc(contaId)
                .stream()
                .map(mapper::toDomain)
                .toList();
    }
}