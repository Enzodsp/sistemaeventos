package br.edu.ifpr.bsi.sistemaeventos.model.evento;

import java.time.LocalDateTime;

public record EventoResponseDTO(
        Long id,
        String nome,
        String descricao,
        LocalDateTime dataHora,
        Integer capacidade,
        Long categoriaId,
        String categoriaNome,
        Long localId,
        String localNome,
        Long organizadorId,
        String organizadorNome,
        String organizadorEmail,
        LocalDateTime dataCriacao,
        LocalDateTime dataAtualizacao
) {
}
