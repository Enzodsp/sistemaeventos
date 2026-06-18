package br.edu.ifpr.bsi.sistemaeventos.model.evento;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

/**
 * DTO de entrada para criação e atualização de eventos.
*/
public record EventoRequestDTO(

        @NotBlank(message = "O nome do evento é obrigatório.")
        String nome,

        String descricao,

        @NotNull(message = "A data e hora do evento são obrigatórias.")
        @Future(message = "A data do evento deve ser uma data futura.")
        LocalDateTime dataHora,

        @NotNull(message = "A capacidade é obrigatória.")
        @Min(value = 1, message = "A capacidade deve ser de no mínimo 1 pessoa.")
        Integer capacidade,

        @NotNull(message = "A categoria é obrigatória.")
        Long categoriaId,

        @NotNull(message = "O local é obrigatório.")
        Long localId,

        @NotNull(message = "O organizador do evento é obrigatório.")
        Long organizadorId,

        StatusEvento status
) {
}
