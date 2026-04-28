package br.edu.ifpr.bsi.sistemaeventos.model.evento;

import java.time.LocalDateTime;

public record EventoRequestDTO(
        String nome,
        String descricao,
        LocalDateTime dataHora,
        Integer capacidade,
        Long categoriaId,
        Long localId,
        Long organizadorId
) {
}
