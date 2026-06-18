package br.edu.ifpr.bsi.sistemaeventos.model.inscricao;

import jakarta.validation.constraints.NotNull;

/**
 * DTO de entrada para criação de inscrições.
 */
public record InscricaoRequestDTO(

        @NotNull(message = "O evento da inscrição é obrigatório.")
        Long eventoId,

        @NotNull(message = "O participante da inscrição é obrigatório.")
        Long participanteId,

        StatusInscricao status
) {
}
