package br.edu.ifpr.bsi.sistemaeventos.repositories;

import br.edu.ifpr.bsi.sistemaeventos.model.inscricao.Inscricao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface InscricaoRepository extends JpaRepository<Inscricao, Long> {

    List<Inscricao> findByEventoId(Long eventoId);

    List<Inscricao> findByParticipanteId(Long participanteId);

    //Verificar se um participante já está inscrito em um evento
    boolean existsByEventoIdAndParticipanteId(Long eventoId, Long participanteId);

    //inscrições com status específico
    @Query("SELECT i FROM Inscricao i WHERE i.status = :status")
    List<Inscricao> findAllByStatus(@Param("status") String status);

    //contar inscrições por evento
    @Query(nativeQuery = true,
            value = "SELECT evento_id, COUNT(*) FROM tb_inscricao GROUP BY evento_id")
    List<Object[]> contarInscricoesPorEvento();
}
