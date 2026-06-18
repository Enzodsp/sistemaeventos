package br.edu.ifpr.bsi.sistemaeventos.model.inscricao;

import java.time.LocalDateTime;

/**
 * DTO de resposta completa de uma inscrição.
 */
public record InscricaoResponseDTO(
        Long id,
        Long eventoId,
        String eventoNome,
        Long participanteId,
        String participanteNome,
        String participanteEmail,
        LocalDateTime dataInscricao,
        StatusInscricao status,
        LocalDateTime dataCriacao,
        LocalDateTime dataAtualizacao
) {
}
