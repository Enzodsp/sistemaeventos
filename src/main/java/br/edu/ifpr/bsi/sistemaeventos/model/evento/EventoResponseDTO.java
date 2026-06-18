package br.edu.ifpr.bsi.sistemaeventos.model.evento;

import java.time.LocalDateTime;

/**
 * DTO de resposta completa de um evento.
 */
public record EventoResponseDTO(
        Long id,
        String nome,
        String descricao,
        LocalDateTime dataHora,
        Integer capacidade,
        String bannerUrl,
        StatusEvento status,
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
