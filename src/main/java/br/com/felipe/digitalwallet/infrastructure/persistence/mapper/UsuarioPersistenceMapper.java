package br.com.felipe.digitalwallet.infrastructure.persistence.mapper;

import br.com.felipe.digitalwallet.core.domain.entity.Usuario;
import br.com.felipe.digitalwallet.infrastructure.persistence.entity.UsuarioJpaEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UsuarioPersistenceMapper {

    UsuarioJpaEntity toJpaEntity(Usuario usuario);

    Usuario toDomain(UsuarioJpaEntity entity);
}