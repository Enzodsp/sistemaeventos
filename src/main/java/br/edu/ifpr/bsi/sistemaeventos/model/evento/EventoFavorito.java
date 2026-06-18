package br.edu.ifpr.bsi.sistemaeventos.model.evento;

import br.edu.ifpr.bsi.sistemaeventos.model.GenericModel;
import br.edu.ifpr.bsi.sistemaeventos.model.usuario.Usuario;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(
    name = "tb_evento_favorito",
    uniqueConstraints = @UniqueConstraint(
        name = "uk_usuario_evento_favorito",
        columnNames = {"usuario_id", "evento_id"}
    )
)
public class EventoFavorito extends GenericModel {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "evento_id", nullable = false)
    private Evento evento;
}
