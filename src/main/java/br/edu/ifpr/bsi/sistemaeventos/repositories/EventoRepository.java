package br.edu.ifpr.bsi.sistemaeventos.repositories;

import br.edu.ifpr.bsi.sistemaeventos.model.evento.Evento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface EventoRepository extends JpaRepository<Evento, Long> {

    //Buscar por nome exato
    List<Evento> findByNome(String nome);

    //Buscar por categoria
    List<Evento> findByCategoriaId(Long categoriaId);

    //Buscar por local
    List<Evento> findByLocalId(Long localId);

    //Buscar eventos após uma data
    List<Evento> findByDataHoraAfter(LocalDateTime data);

    //eventos cujo nome contenha determinada string
    @Query("SELECT e FROM Evento e WHERE e.nome LIKE %:nome%")
    List<Evento> buscarPorNomeLike(@Param("nome") String nome);

    //eventos com capacidade maior que X, limitando resultados
    @Query(nativeQuery = true,
            value = "SELECT * FROM tb_evento WHERE capacidade >= :capacidade LIMIT :limit")
    List<Evento> findByCapacidadeMin(@Param("capacidade") Integer capacidade,
                                     @Param("limit") int limit);
}
