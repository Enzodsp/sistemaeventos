package br.edu.ifpr.bsi.sistemaeventos.model.auth;

import br.edu.ifpr.bsi.sistemaeventos.model.GenericModel;
import br.edu.ifpr.bsi.sistemaeventos.model.usuario.Usuario;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

/**
 * Entidade que representa um Refresh Token armazenado no banco de dados.
 *   Cada refresh token é um UUID único, armazenado como cookie httpOnly no cliente.
 *   A cada uso, o token é revogado e um novo é gerado (rotação one-time use).
 */
@Getter
@Setter
@Entity
@Table(name = "tb_refresh_token")
public class RefreshToken extends GenericModel {

    /** Valor UUID do token — enviado ao cliente como cookie httpOnly. */
    @Column(nullable = false, unique = true, length = 36)
    private String token;

    /** Usuário ao qual este refresh token pertence. */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    /** Momento de expiração do token (UTC). */
    @Column(name = "data_expiracao", nullable = false)
    private Instant dataExpiracao;

    /** Indica se este token já foi revogado (por logout, rotação ou suspeita de comprometimento).  */
    @Column(nullable = false)
    private boolean revogado = false;
}
