package br.com.felipe.digitalwallet.infrastructure.presentation.mapper;

import br.com.felipe.digitalwallet.core.application.command.CadastrarUsuarioCommand;
import br.com.felipe.digitalwallet.core.domain.entity.Usuario;
import br.com.felipe.digitalwallet.infrastructure.presentation.dto.request.CadastrarUsuarioRequest;
import br.com.felipe.digitalwallet.infrastructure.presentation.dto.response.UsuarioResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UsuarioWebMapper {

    CadastrarUsuarioCommand toCommand(CadastrarUsuarioRequest request);

    UsuarioResponse toResponse(Usuario usuario);
}