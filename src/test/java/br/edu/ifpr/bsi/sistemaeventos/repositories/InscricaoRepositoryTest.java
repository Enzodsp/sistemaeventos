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
class InscricaoRepositoryTest {

    @Autowired private InscricaoRepository inscricaoRepository;
    @Autowired private EventoRepository eventoRepository;
    @Autowired private ParticipanteRepository participanteRepository;
    @Autowired private CategoriaRepository categoriaRepository;
    @Autowired private LocalRepository localRepository;
    @Autowired private UsuarioRepository usuarioRepository;

    @Test
    void testExistsByEventoIdAndParticipanteId() {
        Categoria categoria = categoriaRepository.save(TestDataFactory.categoria("Negócios"));
        Local local = localRepository.save(TestDataFactory.local());
        Usuario usuario = usuarioRepository.save(TestDataFactory.usuario());
        Evento evento = eventoRepository.save(TestDataFactory.evento(categoria, local, usuario, "Business Day"));

        Participante participante = participanteRepository.save(
                TestDataFactory.participante("João", "12345678901", "joao@test.com")
        );

        Inscricao inscricao = new Inscricao();
        inscricao.setEvento(evento);
        inscricao.setParticipante(participante);
        inscricao.setStatus("PENDENTE");
        inscricaoRepository.save(inscricao);

        Assertions.assertTrue(inscricaoRepository.existsByEventoIdAndParticipanteId(evento.getId(), participante.getId()));
        List<Inscricao> inscricoes = inscricaoRepository.findByEventoId(evento.getId());
        Assertions.assertEquals(1, inscricoes.size());
    }
}
