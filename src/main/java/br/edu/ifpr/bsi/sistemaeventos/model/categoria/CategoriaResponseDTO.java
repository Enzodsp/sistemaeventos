package br.edu.ifpr.bsi.sistemaeventos.model.categoria;

import java.time.LocalDateTime;

public record CategoriaResponseDTO(
        Long id,
        String nome,
        String descricao,
        LocalDateTime dataCriacao,
        LocalDateTime dataAtualizacao
) {
}
