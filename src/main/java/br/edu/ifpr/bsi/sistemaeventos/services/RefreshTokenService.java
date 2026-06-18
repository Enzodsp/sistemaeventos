package br.edu.ifpr.bsi.sistemaeventos.services;

import br.edu.ifpr.bsi.sistemaeventos.exceptions.NotFoundException;
import br.edu.ifpr.bsi.sistemaeventos.model.auth.RefreshToken;
import br.edu.ifpr.bsi.sistemaeventos.model.usuario.Usuario;
import br.edu.ifpr.bsi.sistemaeventos.repositories.RefreshTokenRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;
import java.util.UUID;

/**
 * Serviço responsável pelo ciclo de vida dos Refresh Tokens.
 */
@Service
public class RefreshTokenService {

    @Autowired
    private RefreshTokenRepository refreshTokenRepository;

    @Value("${jwt.refresh-expiration:604800000}")
    private Long refreshExpiration;

    /** Cria e persiste um novo refresh token para o usuário.  */
    @Transactional
    public RefreshToken criarRefreshToken(Usuario usuario) {
        RefreshToken token = new RefreshToken();
        token.setToken(UUID.randomUUID().toString());
        token.setUsuario(usuario);
        token.setDataExpiracao(Instant.now().plusMillis(refreshExpiration));
        token.setRevogado(false);
        return refreshTokenRepository.save(token);
    }

    /** Valida um refresh token pelo seu valor UUID. */
    public RefreshToken validarRefreshToken(String tokenValue) {
        RefreshToken refreshToken = refreshTokenRepository.findByToken(tokenValue)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED, "Refresh token inválido ou não encontrado."));

        if (refreshToken.isRevogado()) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED, "Refresh token já foi revogado.");
        }

        if (refreshToken.getDataExpiracao().isBefore(Instant.now())) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED, "Refresh token expirado. Faça login novamente.");
        }

        return refreshToken;
    }

    /** Rotaciona o refresh token: revoga o atual e cria um novo.  */
    @Transactional
    public RefreshToken rotacionarRefreshToken(RefreshToken tokenAntigo) {
        tokenAntigo.setRevogado(true);
        refreshTokenRepository.save(tokenAntigo);
        return criarRefreshToken(tokenAntigo.getUsuario());
    }

    /** Revoga um refresh token pelo seu valor UUID. Chamado no logout. */
    @Transactional
    public void revogarRefreshToken(String tokenValue) {
        refreshTokenRepository.findByToken(tokenValue).ifPresent(rt -> {
            rt.setRevogado(true);
            refreshTokenRepository.save(rt);
        });
    }
}
