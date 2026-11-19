package br.com.felipe.digitalwallet.infrastructure.persistence.mapper;

import br.com.felipe.digitalwallet.core.domain.entity.Transacao;
import br.com.felipe.digitalwallet.infrastructure.persistence.entity.TransacaoJpaEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TransacaoPersistenceMapper {

    TransacaoJpaEntity toJpaEntity(Transacao domain);

    Transacao toDomain(TransacaoJpaEntity entity);
}