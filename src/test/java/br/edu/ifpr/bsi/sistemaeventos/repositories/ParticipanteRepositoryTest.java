package br.edu.ifpr.bsi.sistemaeventos.repositories;

import br.edu.ifpr.bsi.sistemaeventos.model.categoria.Categoria;
import br.edu.ifpr.bsi.sistemaeventos.model.evento.Evento;
import br.edu.ifpr.bsi.sistemaeventos.model.inscricao.Inscricao;
import br.edu.ifpr.bsi.sistemaeventos.model.local.Local;
import br.edu.ifpr.bsi.sistemaeventos.model.participante.Participante;
import br.edu.ifpr.bsi.sistemaeventos.model.usuario.Usuario;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
@Transactional
class ParticipanteRepositoryTest {

    @Autowired private ParticipanteRepository participanteRepository;
    @Autowired private EventoRepository eventoRepository;
    @Autowired private InscricaoRepository inscricaoRepository;
    @Autowired private CategoriaRepository categoriaRepository;
    @Autowired private LocalRepository localRepository;
    @Autowired private UsuarioRepository usuarioRepository;

    @Test
    void testFindParticipantesPorEvento() {
        Categoria categoria = categoriaRepository.save(TestDataFactory.categoria("Tecnologia"));
        Local local = localRepository.save(TestDataFactory.local());
        Usuario usuario = usuarioRepository.save(TestDataFactory.usuario());
        Evento evento = eventoRepository.save(TestDataFactory.evento(categoria, local, usuario, "Tech Conference"));

        Participante participante = participanteRepository.save(
                TestDataFactory.participante("Maria", "98765432100", "maria@test.com")
        );

        Inscricao inscricao = new Inscricao();
        inscricao.setEvento(evento);
        inscricao.setParticipante(participante);
        inscricao.setStatus("CONFIRMADA");
        inscricaoRepository.save(inscricao);

        List<Participante> participantes = participanteRepository.findParticipantesPorEvento(evento.getId());
        Assertions.assertFalse(participantes.isEmpty());
        Assertions.assertEquals(participante.getId(), participantes.get(0).getId());
    }
}
