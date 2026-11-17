package br.com.felipe.digitalwallet.infrastructure.persistence.mapper;

import br.com.felipe.digitalwallet.core.domain.entity.Conta;
import br.com.felipe.digitalwallet.infrastructure.persistence.entity.ContaJpaEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ContaPersistenceMapper {
    ContaJpaEntity toJpaEntity(Conta domain);
    Conta toDomain(ContaJpaEntity entity);
}
