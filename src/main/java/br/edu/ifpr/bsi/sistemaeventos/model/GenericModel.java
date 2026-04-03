package br.edu.ifpr.bsi.sistemaeventos.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.io.Serializable;
import java.time.LocalDateTime;

@MappedSuperclass
@Getter
@Setter
public class GenericModel implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "data_criacao", updatable = false)
    private LocalDateTime dataCriacao;

    @Column(name = "data_atualizacao")
    private LocalDateTime dataAtualizacao;

    @PrePersist
    protected void onCreate() {
        LocalDateTime now = LocalDateTime.now();

        dataCriacao = now;
        dataAtualizacao = now;

        if (this instanceof br.edu.ifpr.bsi.sistemaeventos.model.inscricao.Inscricao inscricao) {
            if (inscricao.getDataInscricao() == null) {
                inscricao.setDataInscricao(now);
            }
        }
    }

    @PreUpdate
    protected void onUpdate() {
        dataAtualizacao = LocalDateTime.now();
    }
}