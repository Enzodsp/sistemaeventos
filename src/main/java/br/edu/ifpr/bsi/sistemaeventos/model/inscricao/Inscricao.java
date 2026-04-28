package br.edu.ifpr.bsi.sistemaeventos.model.inscricao;

import br.edu.ifpr.bsi.sistemaeventos.model.GenericModel;
import br.edu.ifpr.bsi.sistemaeventos.model.evento.Evento;
import br.edu.ifpr.bsi.sistemaeventos.model.participante.Participante;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "tb_inscricao")
public class Inscricao extends GenericModel {
    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "evento_id", nullable = false)
    private Evento evento;

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "participante_id", nullable = false)
    private Participante participante;

    @CreationTimestamp
    @Column(name = "data_inscricao", updatable = false, nullable = false)
    private LocalDateTime dataInscricao;

    private String status;
}
