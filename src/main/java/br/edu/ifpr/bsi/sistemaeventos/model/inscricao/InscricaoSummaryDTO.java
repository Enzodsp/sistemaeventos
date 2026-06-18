package br.edu.ifpr.bsi.sistemaeventos.model.inscricao;

import java.time.LocalDateTime;

/**
 * DTO resumido de inscrição para uso em dashboards do participante e do organizador.
 */
public record InscricaoSummaryDTO(
        Long id,
        Long eventoId,
        String eventoNome,
        Long participanteId,
        String participanteNome,
        StatusInscricao status,
        LocalDateTime dataInscricao
) {
}
