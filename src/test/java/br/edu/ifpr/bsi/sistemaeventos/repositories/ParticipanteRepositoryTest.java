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
class ParticipanteRepositoryTest {

    @Autowired
    private ParticipanteRepository participanteRepository;

    @Autowired
    private EventoRepository eventoRepository;

    @Autowired
    private InscricaoRepository inscricaoRepository;

    @Test
    public void testInsert() {
        Participante participante = new Participante();
        participante.setNome("João Silva");
        participante.setCpf("12345678901");
        participante.setEmail("joao@email.com");
        participante.setTelefone("1199999999");
        participante = participanteRepository.save(participante);

        Participante inserido = participanteRepository.findById(participante.getId()).orElse(null);
        Assertions.assertNotNull(inserido, "O participante não foi inserido.");
        Assertions.assertEquals("João Silva", inserido.getNome(), "O nome do participante não corresponde.");
    }

    @Test
    public void testUpdate() {
        Participante participante = new Participante();
        participante.setNome("Maria");
        participante.setCpf("98765432100");
        participante.setEmail("maria@email.com");
        Participante participanteAtualizar = participanteRepository.save(participante);

        participanteAtualizar.setNome("Maria Santos");
        participanteAtualizar = participanteRepository.save(participanteAtualizar);

        Participante atualizado = participanteRepository.findById(participanteAtualizar.getId()).get();
        Assertions.assertEquals("Maria Santos", atualizado.getNome(), "O nome do participante não foi atualizado.");
    }

    @Test
    public void testDelete() {
        Participante participante = new Participante();
        participante.setNome("Carlos");
        participante.setCpf("11122233344");
        Participante participanteDeletar = participanteRepository.save(participante);
        participanteRepository.delete(participanteDeletar);

        Participante deletado = participanteRepository.findById(participante.getId()).orElse(null);
        Assertions.assertNull(deletado, "O participante ainda existe no banco.");
    }

    @Test
    public void testListar() {
        Participante p1 = new Participante();
        p1.setNome("Participante A");
        participanteRepository.save(p1);

        Participante p2 = new Participante();
        p2.setNome("Participante B");
        participanteRepository.save(p2);

        long inicio = System.currentTimeMillis();
        List<Participante> participantes = participanteRepository.findAll();
        long fim = System.currentTimeMillis();

        Assertions.assertFalse(participantes.isEmpty(), "A consulta não retornou resultados.");
        Assertions.assertTrue((fim - inicio) < 300, "A consulta demorou mais de 0,3 segundos.");
    }

    @Test
    public void testFindByNome() {
        Participante participante = new Participante();
        participante.setNome("João Silva");
        participanteRepository.save(participante);

        List<Participante> encontrados = participanteRepository.findByNome("João Silva");
        Assertions.assertFalse(encontrados.isEmpty(), "Nenhum participante encontrado com o nome especificado.");
    }

    @Test
    public void testFindByCpf() {
        Participante participante = new Participante();
        participante.setNome("Teste");
        participante.setCpf("12345678901");
        participanteRepository.save(participante);

        List<Participante> encontrados = participanteRepository.findByCpf("12345678901");
        Assertions.assertFalse(encontrados.isEmpty(), "Nenhum participante encontrado com o CPF especificado.");
    }

    @Test
    public void testFindByEmail() {
        Participante participante = new Participante();
        participante.setNome("Teste");
        participante.setEmail("teste@email.com");
        participanteRepository.save(participante);

        List<Participante> encontrados = participanteRepository.findByEmail("teste@email.com");
        Assertions.assertFalse(encontrados.isEmpty(), "Nenhum participante encontrado com o email especificado.");
    }

    @Test
    public void testGetAllByNomeLike() {
        Participante participante = new Participante();
        participante.setNome("Eduardo Silva");
        participante.setCpf("11122233344");
        participanteRepository.save(participante);

        List<Participante> encontrados = participanteRepository.getAllByNomeLike("Edu");
        Assertions.assertFalse(encontrados.isEmpty(), "Nenhum participante encontrado com o nome contendo 'Edu'.");
        Assertions.assertTrue(encontrados.get(0).getNome().contains("Edu"), "O nome não contém o texto buscado.");
    }

    @Test
    public void testFindParticipantesPorEvento() {
        //cria um evento
        Evento evento = new Evento();
        evento.setNome("Tech Conference");
        evento.setDataHora(LocalDateTime.now().plusDays(10));
        evento.setCapacidade(100);
        evento = eventoRepository.save(evento);

        //cria um participante
        Participante participante = new Participante();
        participante.setNome("João");
        participante.setCpf("12345678901");
        participante = participanteRepository.save(participante);

        //cria a inscrição
        Inscricao inscricao = new Inscricao();
        inscricao.setEvento(evento);
        inscricao.setParticipante(participante);
        inscricao.setStatus("CONFIRMADA");
        inscricaoRepository.save(inscricao);

        //busca participantes por evento
        List<Participante> participantes = participanteRepository.findParticipantesPorEvento(evento.getId());
        Assertions.assertFalse(participantes.isEmpty(), "Nenhum participante encontrado para o evento.");
        Assertions.assertEquals(participante.getId(), participantes.get(0).getId(), "O participante retornado não corresponde.");
    }
}