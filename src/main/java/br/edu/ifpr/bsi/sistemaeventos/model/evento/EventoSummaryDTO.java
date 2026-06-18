package br.edu.ifpr.bsi.sistemaeventos.model.evento;

import java.time.LocalDateTime;

/**
 * DTO resumido de evento para uso em listagens, dashboards e respostas aninhadas.
 */
public record EventoSummaryDTO(
        Long id,
        String nome,
        LocalDateTime dataHora,
        Integer capacidade,
        String bannerUrl,
        String categoriaNome,
        String localNome,
        StatusEvento status
) {
}
