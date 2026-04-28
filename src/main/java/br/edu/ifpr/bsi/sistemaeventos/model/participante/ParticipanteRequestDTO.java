package br.edu.ifpr.bsi.sistemaeventos.model.participante;

public record ParticipanteRequestDTO(
        String nome,
        String cpf,
        String email,
        String telefone
) {
}
