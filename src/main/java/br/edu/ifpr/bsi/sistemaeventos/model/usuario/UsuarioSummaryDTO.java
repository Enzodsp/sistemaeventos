package br.edu.ifpr.bsi.sistemaeventos.model.usuario;

/**
 * DTO resumido do usuário para embutir em outros DTOs
 */
public record UsuarioSummaryDTO(
        Long id,
        String nome,
        String email,
        String fotoPerfil,
        Role role
) {
}
