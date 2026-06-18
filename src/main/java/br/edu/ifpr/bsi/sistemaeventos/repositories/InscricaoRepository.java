package br.edu.ifpr.bsi.sistemaeventos.repositories;

import br.edu.ifpr.bsi.sistemaeventos.model.inscricao.Inscricao;
import br.edu.ifpr.bsi.sistemaeventos.model.inscricao.StatusInscricao;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InscricaoRepository extends JpaRepository<Inscricao, Long> {

    Page<Inscricao> findAll(Pageable pageable);

    List<Inscricao> findByEventoId(Long eventoId);

    Page<Inscricao> findByEventoId(Long eventoId, Pageable pageable);


    List<Inscricao> findByUsuarioId(Long usuarioId);

    Page<Inscricao> findByUsuarioId(Long usuarioId, Pageable pageable);


    boolean existsByEventoIdAndUsuarioId(Long eventoId, Long usuarioId);

    @Query("SELECT i FROM Inscricao i WHERE i.status = :status")
    List<Inscricao> findAllByStatus(@Param("status") StatusInscricao status);

    @Query("SELECT i FROM Inscricao i WHERE i.status = :status")
    Page<Inscricao> findAllByStatus(@Param("status") StatusInscricao status, Pageable pageable);

    @Query(nativeQuery = true,
            value = "SELECT evento_id, COUNT(*) FROM tb_inscricao GROUP BY evento_id")
    List<Object[]> contarInscricoesPorEvento();

    long countByEventoId(Long eventoId);
}
