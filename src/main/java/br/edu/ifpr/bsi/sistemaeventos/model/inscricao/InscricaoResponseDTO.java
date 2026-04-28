package br.edu.ifpr.bsi.sistemaeventos.model.inscricao;

import java.time.LocalDateTime;

public record InscricaoResponseDTO(
        Long id,
        Long eventoId,
        String eventoNome,
        Long participanteId,
        String participanteNome,
        String participanteEmail,
        LocalDateTime dataInscricao,
        String status,
        LocalDateTime dataCriacao,
        LocalDateTime dataAtualizacao
) {
}
