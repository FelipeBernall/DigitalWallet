package br.com.felipe.digitalwallet.infrastructure.persistence.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;
import lombok.*;

@Entity
@Table(name = "conta")
@Getter @Setter @NoArgsConstructor(access = AccessLevel.PROTECTED) @AllArgsConstructor
public class ContaJpaEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "usuario_id", nullable = false, unique = true)
    private Long usuarioId;
    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal saldo;
    @Column(name = "criada_em", nullable = false)
    private Instant criadaEm;
}
