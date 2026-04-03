package br.edu.ifpr.bsi.sistemaeventos.model.participante;

import br.edu.ifpr.bsi.sistemaeventos.model.GenericModel;
import br.edu.ifpr.bsi.sistemaeventos.model.inscricao.Inscricao;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "tb_participante")
public class Participante extends GenericModel {
    @Column(nullable = false)
    private String nome;

    @Column(unique = true)
    private String cpf;

    @Column(unique = true)
    private String email;

    private String telefone;

    @OneToMany(mappedBy = "participante", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Inscricao> inscricoes;
}