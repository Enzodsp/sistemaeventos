package br.edu.ifpr.bsi.sistemaeventos.repositories;

import br.edu.ifpr.bsi.sistemaeventos.model.evento.Evento;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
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


    @Query("SELECT DISTINCT e FROM Evento e LEFT JOIN FETCH e.categoria LEFT JOIN FETCH e.local LEFT JOIN FETCH e.organizador")
    List<Evento> findAllWithRelationships();

    @Query("""
            SELECT e FROM Evento e
            LEFT JOIN e.categoria c
            LEFT JOIN e.local l
            LEFT JOIN e.organizador o
            WHERE (CAST(:nome AS string) IS NULL OR LOWER(e.nome) LIKE LOWER(CONCAT('%', CAST(:nome AS string), '%')))
              AND (:categoriaId IS NULL OR c.id = :categoriaId)
              AND (:localId IS NULL OR l.id = :localId)
              AND (:organizadorId IS NULL OR o.id = :organizadorId)
              AND (CAST(:dataMin AS timestamp) IS NULL OR e.dataHora >= :dataMin)
              AND (:capacidadeMin IS NULL OR e.capacidade >= :capacidadeMin)
            ORDER BY e.dataHora ASC
            """)
    List<Evento> buscarComFiltros(@Param("nome") String nome,
                                  @Param("categoriaId") Long categoriaId,
                                  @Param("localId") Long localId,
                                  @Param("organizadorId") Long organizadorId,
                                  @Param("dataMin") LocalDateTime dataMin,
                                  @Param("capacidadeMin") Integer capacidadeMin);


    @Query(value = """
            SELECT DISTINCT e FROM Evento e
            LEFT JOIN FETCH e.categoria c
            LEFT JOIN FETCH e.local l
            LEFT JOIN FETCH e.organizador o
            WHERE (CAST(:nome AS string) IS NULL OR LOWER(e.nome) LIKE LOWER(CONCAT('%', CAST(:nome AS string), '%')))
              AND (:categoriaId IS NULL OR c.id = :categoriaId)
              AND (:localId IS NULL OR l.id = :localId)
              AND (:organizadorId IS NULL OR o.id = :organizadorId)
              AND (CAST(:dataMin AS timestamp) IS NULL OR e.dataHora >= :dataMin)
              AND (:capacidadeMin IS NULL OR e.capacidade >= :capacidadeMin)
            """,
            countQuery = """
            SELECT COUNT(DISTINCT e) FROM Evento e
            LEFT JOIN e.categoria c
            LEFT JOIN e.local l
            LEFT JOIN e.organizador o
            WHERE (CAST(:nome AS string) IS NULL OR LOWER(e.nome) LIKE LOWER(CONCAT('%', CAST(:nome AS string), '%')))
              AND (:categoriaId IS NULL OR c.id = :categoriaId)
              AND (:localId IS NULL OR l.id = :localId)
              AND (:organizadorId IS NULL OR o.id = :organizadorId)
              AND (CAST(:dataMin AS timestamp) IS NULL OR e.dataHora >= :dataMin)
              AND (:capacidadeMin IS NULL OR e.capacidade >= :capacidadeMin)
            """)
    Page<Evento> buscarComFiltrosPaginado(@Param("nome") String nome,
                                          @Param("categoriaId") Long categoriaId,
                                          @Param("localId") Long localId,
                                          @Param("organizadorId") Long organizadorId,
                                          @Param("dataMin") LocalDateTime dataMin,
                                          @Param("capacidadeMin") Integer capacidadeMin,
                                          Pageable pageable);
}
