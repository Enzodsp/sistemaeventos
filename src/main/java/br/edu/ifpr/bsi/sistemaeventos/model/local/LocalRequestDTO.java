package br.edu.ifpr.bsi.sistemaeventos.model.local;

import br.edu.ifpr.bsi.sistemaeventos.model.endereco.EnderecoRequestDTO;

public record LocalRequestDTO(
        String nome,
        EnderecoRequestDTO endereco,
        Integer capacidade
) {
}
