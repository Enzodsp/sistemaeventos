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

    List<Evento> findByNome(String nome);

    List<Evento> findByCategoriaId(Long categoriaId);

    List<Evento> findByLocalId(Long localId);

    List<Evento> findByOrganizadorId(Long organizadorId);

    List<Evento> findByDataHoraAfter(LocalDateTime data);

    @Query("SELECT e FROM Evento e WHERE LOWER(e.nome) LIKE LOWER(CONCAT('%', :nome, '%'))")
    List<Evento> buscarPorNomeLike(@Param("nome") String nome);

    @Query(value = "SELECT * FROM tb_evento WHERE capacidade >= :capacidade LIMIT :limit", nativeQuery = true)
    List<Evento> findByCapacidadeMin(@Param("capacidade") Integer capacidade,
                                     @Param("limit") int limit);

    @Query("""
            SELECT e FROM Evento e
            WHERE (:nome IS NULL OR LOWER(e.nome) LIKE LOWER(CONCAT('%', :nome, '%')))
              AND (:categoriaId IS NULL OR e.categoria.id = :categoriaId)
              AND (:localId IS NULL OR e.local.id = :localId)
              AND (:organizadorId IS NULL OR e.organizador.id = :organizadorId)
              AND (:dataMin IS NULL OR e.dataHora >= :dataMin)
              AND (:capacidadeMin IS NULL OR e.capacidade >= :capacidadeMin)
            ORDER BY e.dataHora ASC
            """)
    List<Evento> buscarComFiltros(@Param("nome") String nome,
                                  @Param("categoriaId") Long categoriaId,
                                  @Param("localId") Long localId,
                                  @Param("organizadorId") Long organizadorId,
                                  @Param("dataMin") LocalDateTime dataMin,
                                  @Param("capacidadeMin") Integer capacidadeMin);
}
