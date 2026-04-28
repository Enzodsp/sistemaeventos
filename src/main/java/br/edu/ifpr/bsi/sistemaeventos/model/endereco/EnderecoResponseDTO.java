package br.edu.ifpr.bsi.sistemaeventos.model.endereco;

public record EnderecoResponseDTO(
        Long id,
        String rua,
        String numero,
        String complemento,
        String bairro,
        String cidade,
        String estado,
        String cep,
        String pais
) {
}
