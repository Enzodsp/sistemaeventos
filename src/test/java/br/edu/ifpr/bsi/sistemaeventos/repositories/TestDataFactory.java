package br.edu.ifpr.bsi.sistemaeventos.repositories;

import br.edu.ifpr.bsi.sistemaeventos.model.categoria.Categoria;
import br.edu.ifpr.bsi.sistemaeventos.model.endereco.Endereco;
import br.edu.ifpr.bsi.sistemaeventos.model.evento.Evento;
import br.edu.ifpr.bsi.sistemaeventos.model.local.Local;
import br.edu.ifpr.bsi.sistemaeventos.model.participante.Participante;
import br.edu.ifpr.bsi.sistemaeventos.model.usuario.Usuario;

import java.time.LocalDateTime;

public final class TestDataFactory {
    private TestDataFactory() {}

    public static Endereco endereco() {
        Endereco endereco = new Endereco();
        endereco.setRua("Rua A");
        endereco.setNumero("100");
        endereco.setBairro("Centro");
        endereco.setCidade("Curitiba");
        endereco.setEstado("PR");
        endereco.setCep("80000-000");
        endereco.setPais("Brasil");
        return endereco;
    }

    public static Local local() {
        Local local = new Local();
        local.setNome("Centro de Eventos");
        local.setCapacidade(300);
        local.setEndereco(endereco());
        return local;
    }

    public static Categoria categoria(String nome) {
        Categoria categoria = new Categoria();
        categoria.setNome(nome);
        categoria.setDescricao("Descrição " + nome);
        return categoria;
    }

    public static Usuario usuario() {
        Usuario usuario = new Usuario();
        usuario.setNome("Organizador Teste");
        usuario.setEmail("organizador" + System.nanoTime() + "@mail.com");
        usuario.setSenha("123456");
        usuario.setCpf(String.valueOf(System.nanoTime()).substring(0, 11));
        usuario.setTelefone("41999999999");
        return usuario;
    }

    public static Evento evento(Categoria categoria, Local local, Usuario usuario, String nome) {
        Evento evento = new Evento();
        evento.setNome(nome);
        evento.setDescricao("Descrição do evento");
        evento.setDataHora(LocalDateTime.now().plusDays(10));
        evento.setCapacidade(100);
        evento.setCategoria(categoria);
        evento.setLocal(local);
        evento.setOrganizador(usuario);
        return evento;
    }

    public static Participante participante(String nome, String cpf, String email) {
        Participante participante = new Participante();
        participante.setNome(nome);
        participante.setCpf(cpf);
        participante.setEmail(email);
        participante.setTelefone("41999999999");
        return participante;
    }
}
