package br.edu.ifpr.bsi.sistemaeventos.repositories;

import br.edu.ifpr.bsi.sistemaeventos.model.evento.Evento;
import br.edu.ifpr.bsi.sistemaeventos.model.inscricao.Inscricao;
import br.edu.ifpr.bsi.sistemaeventos.model.participante.Participante;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;
import java.util.List;

@SpringBootTest
@Transactional
class InscricaoRepositoryTest {

    @Autowired
    private InscricaoRepository inscricaoRepository;

    @Autowired
    private EventoRepository eventoRepository;

    @Autowired
    private ParticipanteRepository participanteRepository;

    @Test
    public void testInsert() {
        // Cria evento
        Evento evento = new Evento();
        evento.setNome("Workshop Java");
        evento.setDataHora(LocalDateTime.now().plusDays(5));
        evento.setCapacidade(30);
        evento = eventoRepository.save(evento);

        // Cria participante
        Participante participante = new Participante();
        participante.setNome("Maria Santos");
        participante.setCpf("98765432100");
        participante.setEmail("maria@email.com");
        participante = participanteRepository.save(participante);

        // Cria inscrição
        Inscricao inscricao = new Inscricao();
        inscricao.setEvento(evento);
        inscricao.setParticipante(participante);
        inscricao.setStatus("PENDENTE");
        inscricao = inscricaoRepository.save(inscricao);

        Inscricao inserida = inscricaoRepository.findById(inscricao.getId()).orElse(null);
        Assertions.assertNotNull(inserida, "A inscrição não foi inserida.");
        Assertions.assertNotNull(inserida.getDataInscricao(), "A data de inscrição não foi preenchida.");
        Assertions.assertEquals("PENDENTE", inserida.getStatus(), "Status incorreto.");
        Assertions.assertNotNull(inserida.getEvento(), "Evento não associado.");
        Assertions.assertNotNull(inserida.getParticipante(), "Participante não associado.");
    }

    @Test
    public void testUpdate() {
        // Setup básico
        Evento evento = new Evento();
        evento.setNome("Evento");
        evento.setDataHora(LocalDateTime.now());
        evento = eventoRepository.save(evento);

        Participante participante = new Participante();
        participante.setNome("João");
        participante = participanteRepository.save(participante);

        Inscricao inscricao = new Inscricao();
        inscricao.setEvento(evento);
        inscricao.setParticipante(participante);
        inscricao.setStatus("PENDENTE");
        Inscricao inscricaoAtualizar = inscricaoRepository.save(inscricao);

        inscricaoAtualizar.setStatus("CONFIRMADA");
        inscricaoAtualizar = inscricaoRepository.save(inscricaoAtualizar);

        Inscricao atualizada = inscricaoRepository.findById(inscricaoAtualizar.getId()).get();
        Assertions.assertEquals("CONFIRMADA", atualizada.getStatus(), "O status da inscrição não foi atualizado.");
    }

    @Test
    public void testDelete() {
        Evento evento = new Evento();
        evento.setNome("Evento");
        evento.setDataHora(LocalDateTime.now());
        evento = eventoRepository.save(evento);

        Participante participante = new Participante();
        participante.setNome("João");
        participante = participanteRepository.save(participante);

        Inscricao inscricao = new Inscricao();
        inscricao.setEvento(evento);
        inscricao.setParticipante(participante);
        Inscricao inscricaoDeletar = inscricaoRepository.save(inscricao);

        Long idDeletar = inscricaoDeletar.getId();
        inscricaoRepository.delete(inscricaoDeletar);

        Inscricao deletada = inscricaoRepository.findById(idDeletar).orElse(null);
        Assertions.assertNull(deletada, "A inscrição ainda existe no banco.");
    }

    @Test
    public void testListar() {
        Evento evento = new Evento();
        evento.setNome("Evento");
        evento.setDataHora(LocalDateTime.now());
        evento = eventoRepository.save(evento);

        Participante participante = new Participante();
        participante.setNome("João");
        participante = participanteRepository.save(participante);

        Inscricao i1 = new Inscricao();
        i1.setEvento(evento);
        i1.setParticipante(participante);
        inscricaoRepository.save(i1);

        Inscricao i2 = new Inscricao();
        i2.setEvento(evento);
        i2.setParticipante(participante);
        inscricaoRepository.save(i2);

        long inicio = System.currentTimeMillis();
        List<Inscricao> inscricoes = inscricaoRepository.findAll();
        long fim = System.currentTimeMillis();

        Assertions.assertFalse(inscricoes.isEmpty(), "A consulta não retornou resultados.");
        Assertions.assertTrue((fim - inicio) < 300, "A consulta demorou mais de 0,3 segundos.");
        Assertions.assertEquals(2, inscricoes.size(), "Número de inscrições incorreto.");
    }

    @Test
    public void testFindByEventoId() {
        Evento evento = new Evento();
        evento.setNome("Evento Teste");
        evento = eventoRepository.save(evento);

        Participante participante = new Participante();
        participante.setNome("Participante");
        participante = participanteRepository.save(participante);

        Inscricao inscricao = new Inscricao();
        inscricao.setEvento(evento);
        inscricao.setParticipante(participante);
        inscricaoRepository.save(inscricao);

        List<Inscricao> inscricoes = inscricaoRepository.findByEventoId(evento.getId());
        Assertions.assertFalse(inscricoes.isEmpty(), "Nenhuma inscrição encontrada para o evento.");
        Assertions.assertEquals(inscricao.getId(), inscricoes.get(0).getId(), "A inscrição retornada não corresponde.");
    }

    @Test
    public void testFindByParticipanteId() {
        Evento evento = new Evento();
        evento.setNome("Evento");
        evento = eventoRepository.save(evento);

        Participante participante = new Participante();
        participante.setNome("Participante");
        participante = participanteRepository.save(participante);

        Inscricao inscricao = new Inscricao();
        inscricao.setEvento(evento);
        inscricao.setParticipante(participante);
        inscricaoRepository.save(inscricao);

        List<Inscricao> inscricoes = inscricaoRepository.findByParticipanteId(participante.getId());
        Assertions.assertFalse(inscricoes.isEmpty(), "Nenhuma inscrição encontrada para o participante.");
        Assertions.assertEquals(inscricao.getId(), inscricoes.get(0).getId(), "A inscrição retornada não corresponde.");
    }

    @Test
    public void testExistsByEventoIdAndParticipanteId() {
        Evento evento = new Evento();
        evento.setNome("Evento");
        evento = eventoRepository.save(evento);

        Participante participante = new Participante();
        participante.setNome("Participante");
        participante = participanteRepository.save(participante);

        Inscricao inscricao = new Inscricao();
        inscricao.setEvento(evento);
        inscricao.setParticipante(participante);
        inscricaoRepository.save(inscricao);

        boolean existe = inscricaoRepository.existsByEventoIdAndParticipanteId(evento.getId(), participante.getId());
        Assertions.assertTrue(existe, "A inscrição deveria existir.");

        boolean naoExiste = inscricaoRepository.existsByEventoIdAndParticipanteId(999L, participante.getId());
        Assertions.assertFalse(naoExiste, "Inscrição com evento inexistente não deveria existir.");
    }

    @Test
    public void testFindAllByStatus() {
        Evento evento = new Evento();
        evento.setNome("Evento");
        evento = eventoRepository.save(evento);

        Participante participante = new Participante();
        participante.setNome("Participante");
        participante = participanteRepository.save(participante);

        Inscricao pendente = new Inscricao();
        pendente.setEvento(evento);
        pendente.setParticipante(participante);
        pendente.setStatus("PENDENTE");
        inscricaoRepository.save(pendente);

        Inscricao confirmada = new Inscricao();
        confirmada.setEvento(evento);
        confirmada.setParticipante(participante);
        confirmada.setStatus("CONFIRMADA");
        inscricaoRepository.save(confirmada);

        List<Inscricao> pendentes = inscricaoRepository.findAllByStatus("PENDENTE");
        Assertions.assertEquals(1, pendentes.size(), "Deveria ter 1 inscrição pendente.");
        Assertions.assertEquals("PENDENTE", pendentes.get(0).getStatus(), "Status incorreto.");

        List<Inscricao> confirmadas = inscricaoRepository.findAllByStatus("CONFIRMADA");
        Assertions.assertEquals(1, confirmadas.size(), "Deveria ter 1 inscrição confirmada.");
        Assertions.assertEquals("CONFIRMADA", confirmadas.get(0).getStatus(), "Status incorreto.");
    }

    @Test
    public void testContarInscricoesPorEvento() {
        // Cria dois eventos
        Evento evento1 = new Evento();
        evento1.setNome("Evento 1");
        evento1 = eventoRepository.save(evento1);

        Evento evento2 = new Evento();
        evento2.setNome("Evento 2");
        evento2 = eventoRepository.save(evento2);

        // Cria um participante
        Participante participante = new Participante();
        participante.setNome("Participante");
        participante = participanteRepository.save(participante);

        // Inscreve 2 vezes no evento1 e 1 no evento2
        Inscricao i1 = new Inscricao();
        i1.setEvento(evento1);
        i1.setParticipante(participante);
        inscricaoRepository.save(i1);

        Inscricao i2 = new Inscricao();
        i2.setEvento(evento1);
        i2.setParticipante(participante);
        inscricaoRepository.save(i2);

        Inscricao i3 = new Inscricao();
        i3.setEvento(evento2);
        i3.setParticipante(participante);
        inscricaoRepository.save(i3);

        List<Object[]> contagem = inscricaoRepository.contarInscricoesPorEvento();
        Assertions.assertEquals(2, contagem.size(), "Deveria ter contagem para dois eventos.");

        for (Object[] row : contagem) {
            Long eventoId = (Long) row[0];
            Long quantidade = (Long) row[1];
            if (eventoId.equals(evento1.getId())) {
                Assertions.assertEquals(2L, quantidade, "Evento 1 deveria ter 2 inscrições.");
            } else if (eventoId.equals(evento2.getId())) {
                Assertions.assertEquals(1L, quantidade, "Evento 2 deveria ter 1 inscrição.");
            }
        }
    }
}