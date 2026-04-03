package br.edu.ifpr.bsi.sistemaeventos.repositories;

import br.edu.ifpr.bsi.sistemaeventos.model.participante.Participante;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ParticipanteRepository extends JpaRepository<Participante, Long> {

    List<Participante> findByNome(String nome);

    List<Participante> findByCpf(String cpf);

    List<Participante> findByEmail(String email);

    @Query("SELECT p FROM Participante p WHERE p.nome LIKE %:nome%")
    List<Participante> getAllByNomeLike(@Param("nome") String nome);

    //Participantes que já se inscreveram em determinado evento (usando JPQL)
    @Query("SELECT DISTINCT p FROM Participante p JOIN p.inscricoes i WHERE i.evento.id = :eventoId")
    List<Participante> findParticipantesPorEvento(@Param("eventoId") Long eventoId);
}
