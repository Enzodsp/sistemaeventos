package br.edu.ifpr.bsi.sistemaeventos.repositories;

import br.edu.ifpr.bsi.sistemaeventos.model.categoria.Categoria;
import br.edu.ifpr.bsi.sistemaeventos.model.evento.Evento;
import br.edu.ifpr.bsi.sistemaeventos.model.inscricao.Inscricao;
import br.edu.ifpr.bsi.sistemaeventos.model.inscricao.StatusInscricao;
import br.edu.ifpr.bsi.sistemaeventos.model.local.Local;
import br.edu.ifpr.bsi.sistemaeventos.model.usuario.Usuario;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

/**
 * Testa o InscricaoRepository após a migração Fase 5:
 *   Inscricao.participante (Participante) → Inscricao.usuario (Usuario)
 *
 * Mudanças em relação ao teste anterior:
 *  - Removida dependência de ParticipanteRepository (não mais necessária)
 *  - setParticipante() → setUsuario()
 *  - status String → StatusInscricao enum
 *  - existsByEventoIdAndParticipanteId → existsByEventoIdAndUsuarioId
 */
@SpringBootTest
@Transactional
class InscricaoRepositoryTest {

    @Autowired private InscricaoRepository inscricaoRepository;
    @Autowired private EventoRepository eventoRepository;
    @Autowired private CategoriaRepository categoriaRepository;
    @Autowired private LocalRepository localRepository;
    @Autowired private UsuarioRepository usuarioRepository;

    @Test
    void testExistsByEventoIdAndUsuarioId() {
        Categoria categoria = categoriaRepository.save(TestDataFactory.categoria("Negócios"));
        Local local = localRepository.save(TestDataFactory.local());
        // O mesmo Usuario que organiza o evento também se inscreve (simplificação de teste)
        Usuario usuario = usuarioRepository.save(TestDataFactory.usuario());
        Evento evento = eventoRepository.save(TestDataFactory.evento(categoria, local, usuario, "Business Day"));

        Inscricao inscricao = new Inscricao();
        inscricao.setEvento(evento);
        inscricao.setUsuario(usuario);
        inscricao.setStatus(StatusInscricao.PENDENTE);
        inscricaoRepository.save(inscricao);

        Assertions.assertTrue(
                inscricaoRepository.existsByEventoIdAndUsuarioId(evento.getId(), usuario.getId()),
                "Deve retornar true para inscrição existente"
        );

        List<Inscricao> inscricoes = inscricaoRepository.findByEventoId(evento.getId());
        Assertions.assertEquals(1, inscricoes.size(), "Deve encontrar exatamente 1 inscrição para o evento");
    }
}
