package br.edu.ifpr.bsi.sistemaeventos.model.inscricao;

public record InscricaoRequestDTO(
        Long eventoId,
        Long participanteId,
        String status
) {
}
