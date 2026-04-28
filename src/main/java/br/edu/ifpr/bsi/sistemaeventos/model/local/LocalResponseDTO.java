package br.edu.ifpr.bsi.sistemaeventos.model.local;

import br.edu.ifpr.bsi.sistemaeventos.model.endereco.EnderecoResponseDTO;
import java.time.LocalDateTime;

public record LocalResponseDTO(
        Long id,
        String nome,
        EnderecoResponseDTO endereco,
        Integer capacidade,
        LocalDateTime dataCriacao,
        LocalDateTime dataAtualizacao
) {
}
