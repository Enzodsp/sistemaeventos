package br.edu.ifpr.bsi.sistemaeventos.model.usuario;

import java.time.LocalDateTime;

/**
 * DTO de resposta completa do usuário.
 */
public record UsuarioResponseDTO(
        Long id,
        String nome,
        String email,
        String telefone,
        String cpf,
        Role role,
        String fotoPerfil,
        LocalDateTime dataCriacao,
        LocalDateTime dataAtualizacao
) {
}
