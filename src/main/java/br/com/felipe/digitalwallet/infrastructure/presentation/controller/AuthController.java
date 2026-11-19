package br.com.felipe.digitalwallet.infrastructure.presentation.controller;

import br.com.felipe.digitalwallet.core.application.command.LoginCommand;
import br.com.felipe.digitalwallet.core.application.usecase.LoginUseCase;
import br.com.felipe.digitalwallet.infrastructure.presentation.dto.request.LoginRequest;
import br.com.felipe.digitalwallet.infrastructure.presentation.dto.response.TokenResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final LoginUseCase loginUseCase;

    public AuthController(LoginUseCase loginUseCase) {
        this.loginUseCase = loginUseCase;
    }

    @PostMapping("/login")
    public ResponseEntity<TokenResponse> login(
            @Valid @RequestBody LoginRequest request
    ) {
        var command = new LoginCommand(request.email(), request.senha());

        String token = loginUseCase.execute(command);

        return ResponseEntity.ok(new TokenResponse(token, "Bearer"));
    }

    @GetMapping("/me")
    public ResponseEntity<Map<String, String>> me(
            @AuthenticationPrincipal Jwt jwt
    ) {
        return ResponseEntity.ok(Map.of(
                "id", jwt.getSubject(),
                "email", jwt.getClaimAsString("email")
        ));
    }
}