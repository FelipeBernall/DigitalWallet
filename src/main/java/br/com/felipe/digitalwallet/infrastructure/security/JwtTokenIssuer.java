package br.com.felipe.digitalwallet.infrastructure.security;

import br.com.felipe.digitalwallet.core.application.port.out.TokenIssuer;
import br.com.felipe.digitalwallet.core.domain.entity.Usuario;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.*;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.Instant;

@Component
public class JwtTokenIssuer implements TokenIssuer {

    private final JwtEncoder encoder;
    private final long expirationMinutes;

    public JwtTokenIssuer(
            JwtEncoder encoder,
            @Value("${jwt.expiration-minutes}") long expirationMinutes
    ) {
        this.encoder = encoder;
        this.expirationMinutes = expirationMinutes;
    }

    @Override
    public String gerar(Usuario usuario) {

        Instant agora = Instant.now();

        JwtClaimsSet claims = JwtClaimsSet.builder()
                .issuer("digitalwallet")
                .subject(usuario.getId().toString())
                .issuedAt(agora)
                .expiresAt(agora.plus(Duration.ofMinutes(expirationMinutes)))
                .claim("email", usuario.getEmail())
                .build();

        JwsHeader header = JwsHeader.with(MacAlgorithm.HS256).build();

        return encoder.encode(
                JwtEncoderParameters.from(header, claims)
        ).getTokenValue();
    }
}
