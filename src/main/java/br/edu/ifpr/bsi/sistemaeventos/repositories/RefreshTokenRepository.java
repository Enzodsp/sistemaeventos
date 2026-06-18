package br.edu.ifpr.bsi.sistemaeventos.repositories;

import br.edu.ifpr.bsi.sistemaeventos.model.auth.RefreshToken;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Long> {

    /** Busca um refresh token pelo seu valor UUID. Usado na validação e rotação do token.  */
    Optional<RefreshToken> findByToken(String token);

    /** Remove todos os refresh tokens de um usuário específico. */
    @Modifying
    @Query("DELETE FROM RefreshToken rt WHERE rt.usuario.id = :usuarioId")
    void deleteAllByUsuarioId(@Param("usuarioId") Long usuarioId);

    /** Remove tokens já revogados ou expirados. */
    @Modifying
    @Query("DELETE FROM RefreshToken rt WHERE rt.revogado = true OR rt.dataExpiracao < CURRENT_TIMESTAMP")
    void deleteAllRevogadosOuExpirados();
}
