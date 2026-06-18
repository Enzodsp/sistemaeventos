package br.edu.ifpr.bsi.sistemaeventos.model.usuario;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * DTO de entrada para criação e atualização de usuários
 */
public record UsuarioRequestDTO(

        @NotBlank(message = "O nome é obrigatório.")
        String nome,

        @NotBlank(message = "O e-mail é obrigatório.")
        @Email(message = "E-mail inválido.")
        String email,

        @Size(min = 8, message = "A senha deve ter no mínimo 8 caracteres.")
        String senha,

        String telefone,
        String cpf,
        Role role
) {
}
