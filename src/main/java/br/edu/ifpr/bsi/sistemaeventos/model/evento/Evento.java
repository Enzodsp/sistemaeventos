package br.edu.ifpr.bsi.sistemaeventos.model.evento;

import br.edu.ifpr.bsi.sistemaeventos.model.GenericModel;
import br.edu.ifpr.bsi.sistemaeventos.model.categoria.Categoria;
import br.edu.ifpr.bsi.sistemaeventos.model.inscricao.Inscricao;
import br.edu.ifpr.bsi.sistemaeventos.model.local.Local;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "tb_evento")
public class Evento extends GenericModel {
    @Column(nullable = false)
    private String nome;

    private String descricao;

    @Column(name = "data_hora")
    private LocalDateTime dataHora;

    private Integer capacidade;

    @ManyToOne
    @JoinColumn(name = "categoria_id")
    private Categoria categoria;

    @ManyToOne
    @JoinColumn(name = "local_id")
    private Local local;

    @OneToMany(mappedBy = "evento", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Inscricao> inscricoes;
}
