package br.edu.ifpr.bsi.sistemaeventos.model.local;

import br.edu.ifpr.bsi.sistemaeventos.model.GenericModel;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "tb_local")
public class Local extends GenericModel {
    @Column(nullable = false)
    private String nome;

    private String endereco;

    private Integer capacidade;
}