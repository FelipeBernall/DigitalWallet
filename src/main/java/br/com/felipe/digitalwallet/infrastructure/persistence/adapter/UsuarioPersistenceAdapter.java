package br.com.felipe.digitalwallet.infrastructure.persistence.adapter;

import br.com.felipe.digitalwallet.core.application.port.out.UsuarioRepository;
import br.com.felipe.digitalwallet.core.domain.entity.Usuario;
import br.com.felipe.digitalwallet.infrastructure.persistence.entity.UsuarioJpaEntity;
import br.com.felipe.digitalwallet.infrastructure.persistence.mapper.UsuarioPersistenceMapper;
import br.com.felipe.digitalwallet.infrastructure.persistence.repository.UsuarioJpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class UsuarioPersistenceAdapter implements UsuarioRepository {

    private final UsuarioJpaRepository repository;
    private final UsuarioPersistenceMapper mapper;

    public UsuarioPersistenceAdapter(UsuarioJpaRepository repository, UsuarioPersistenceMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public Usuario save(Usuario usuario) {
        UsuarioJpaEntity usuarioEntity = mapper.toJpaEntity(usuario);
        UsuarioJpaEntity usuarioSalvo = repository.save(usuarioEntity);

        return mapper.toDomain(usuarioSalvo);
    }

    @Override
    public boolean existsByEmail(String email) {
        return repository.existsByEmail(email);
    }

    @Override
    public boolean existsByCpf(String cpf) {
        return repository.existsByCpf(cpf);
    }

    @Override
    public Optional<Usuario> findByEmail(String email) {
        return repository.findByEmail(email)
                .map(mapper::toDomain);
    }
}

