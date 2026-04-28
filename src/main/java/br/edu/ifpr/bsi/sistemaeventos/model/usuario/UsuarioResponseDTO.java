package br.edu.ifpr.bsi.sistemaeventos.model.usuario;

import java.time.LocalDateTime;

public record UsuarioResponseDTO(
        Long id,
        String nome,
        String email,
        String telefone,
        String cpf,
        LocalDateTime dataCriacao,
        LocalDateTime dataAtualizacao
) {
}
