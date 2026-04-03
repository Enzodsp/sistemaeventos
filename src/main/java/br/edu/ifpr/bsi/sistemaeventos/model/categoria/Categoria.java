package br.edu.ifpr.bsi.sistemaeventos.model.categoria;

import br.edu.ifpr.bsi.sistemaeventos.model.GenericModel;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "tb_categoria")
public class Categoria extends GenericModel {
    @Column(nullable = false, unique = true)
    private String nome;

    private String descricao;
}