package br.edu.ifpr.bsi.sistemaeventos.model.endereco;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record EnderecoRequestDTO(

        @NotBlank(message = "A rua é obrigatória.")
        String rua,

        @NotBlank(message = "O número é obrigatório.")
        String numero,

        String complemento,

        String bairro,

        @NotBlank(message = "A cidade é obrigatória.")
        String cidade,

        @NotBlank(message = "O estado é obrigatório.")
        @Size(min = 2, max = 2, message = "O estado deve ter exatamente 2 caracteres (sigla).")
        String estado,

        @NotBlank(message = "O CEP é obrigatório.")
        @Pattern(regexp = "\\d{5}-?\\d{3}", message = "CEP inválido. Use o formato 00000-000.")
        String cep,

        String pais
) {
}
