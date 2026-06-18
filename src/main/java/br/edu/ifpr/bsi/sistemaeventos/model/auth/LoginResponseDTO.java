package br.edu.ifpr.bsi.sistemaeventos.model.auth;

import br.edu.ifpr.bsi.sistemaeventos.model.usuario.Role;

/**
 * DTO de resposta para login, registro e refresh token.
 */
public record LoginResponseDTO(
        String accessToken,
        Long id,
        String nome,
        String email,
        Role role,
        String fotoPerfil
) {
}
