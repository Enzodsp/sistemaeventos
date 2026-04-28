package br.edu.ifpr.bsi.sistemaeventos.model.participante;

import java.time.LocalDateTime;

public record ParticipanteResponseDTO(
        Long id,
        String nome,
        String cpf,
        String email,
        String telefone,
        LocalDateTime dataCriacao,
        LocalDateTime dataAtualizacao
) {
}
