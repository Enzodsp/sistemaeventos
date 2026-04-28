package br.edu.ifpr.bsi.sistemaeventos.model.usuario;

public record UsuarioRequestDTO(
        String nome,
        String email,
        String senha,
        String telefone,
        String cpf
) {
}
