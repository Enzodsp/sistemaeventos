package br.edu.ifpr.bsi.sistemaeventos.model.local;

import br.edu.ifpr.bsi.sistemaeventos.model.endereco.EnderecoRequestDTO;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record LocalRequestDTO(

        @NotBlank(message = "O nome do local é obrigatório.")
        String nome,

        @NotNull(message = "O endereço do local é obrigatório.")
        @Valid  // propaga a validação para os campos do EnderecoRequestDTO
        EnderecoRequestDTO endereco,

        @Min(value = 1, message = "A capacidade do local deve ser de no mínimo 1 pessoa.")
        Integer capacidade
) {
}
