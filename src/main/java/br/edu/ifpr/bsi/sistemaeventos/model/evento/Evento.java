package br.edu.ifpr.bsi.sistemaeventos.model.evento;

import br.edu.ifpr.bsi.sistemaeventos.model.GenericModel;
import br.edu.ifpr.bsi.sistemaeventos.model.categoria.Categoria;
import br.edu.ifpr.bsi.sistemaeventos.model.inscricao.Inscricao;
import br.edu.ifpr.bsi.sistemaeventos.model.local.Local;
import br.edu.ifpr.bsi.sistemaeventos.model.usuario.Usuario;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "tb_evento")
public class Evento extends GenericModel {

    @Column(nullable = false)
    private String nome;

    private String descricao;

    @Column(name = "data_hora", nullable = false)
    private LocalDateTime dataHora;

    private Integer capacidade;

    /**
     * URL do banner do evento armazenada no Cloudinary.
     * Definida via endpoint separado (upload de imagem). Nula até o primeiro upload.
     */
    @Column(name = "banner_url")
    private String bannerUrl;

    /**
     * Status do ciclo de vida do evento.
     * Padrão: RASCUNHO (não visível para participantes até ser publicado como ATIVO).
     */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusEvento status = StatusEvento.RASCUNHO;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "categoria_id")
    private Categoria categoria;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "local_id")
    private Local local;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "organizador_id", nullable = false)
    private Usuario organizador;

    @JsonIgnore
    @OneToMany(mappedBy = "evento", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Inscricao> inscricoes = new ArrayList<>();

    /**
     * Favoritos deste evento.
     * Gerenciado via EventoFavorito — não exposto diretamente na resposta.
     */
    @JsonIgnore
    @OneToMany(mappedBy = "evento", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<EventoFavorito> eventosFavoritos = new ArrayList<>();
}
