package br.com.felipe.digitalwallet.infrastructure.presentation.controller;

import br.com.felipe.digitalwallet.core.application.usecase.CadastrarUsuarioUseCase;
import br.com.felipe.digitalwallet.infrastructure.presentation.dto.request.CadastrarUsuarioRequest;
import br.com.felipe.digitalwallet.infrastructure.presentation.dto.response.UsuarioResponse;
import br.com.felipe.digitalwallet.infrastructure.presentation.mapper.UsuarioWebMapper;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    private final CadastrarUsuarioUseCase useCase;
    private final UsuarioWebMapper mapper;

    public UsuarioController(
            CadastrarUsuarioUseCase useCase,
            UsuarioWebMapper mapper
    ) {
        this.useCase = useCase;
        this.mapper = mapper;
    }

    @PostMapping
    public ResponseEntity<UsuarioResponse> cadastrar(
            @Valid @RequestBody CadastrarUsuarioRequest request
    ) {
        var command = mapper.toCommand(request);

        var usuario = useCase.execute(command);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(mapper.toResponse(usuario));
    }
}