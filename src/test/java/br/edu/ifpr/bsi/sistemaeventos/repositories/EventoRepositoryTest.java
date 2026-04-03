package br.edu.ifpr.bsi.sistemaeventos.repositories;

import br.edu.ifpr.bsi.sistemaeventos.model.categoria.Categoria;
import br.edu.ifpr.bsi.sistemaeventos.model.evento.Evento;
import br.edu.ifpr.bsi.sistemaeventos.model.local.Local;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@SpringBootTest
@Transactional
class EventoRepositoryTest {

    @Autowired
    private EventoRepository eventoRepository;

    @Autowired
    private CategoriaRepository categoriaRepository;

    @Autowired
    private LocalRepository localRepository;

    @Test
    public void testInsert() {
        Categoria categoria = new Categoria();
        categoria.setNome("Tecnologia");
        categoria = categoriaRepository.save(categoria);

        Local local = new Local();
        local.setNome("Centro de Eventos");
        local.setCapacidade(200);
        local = localRepository.save(local);

        Evento evento = new Evento();
        evento.setNome("Dev Summit");
        evento.setDescricao("Maior evento de desenvolvimento");
        evento.setDataHora(LocalDateTime.now().plusMonths(1));
        evento.setCapacidade(150);
        evento.setCategoria(categoria);
        evento.setLocal(local);
        evento = eventoRepository.save(evento);

        Evento inserido = eventoRepository.findById(evento.getId()).orElse(null);
        Assertions.assertNotNull(inserido, "O evento não foi inserido.");
        Assertions.assertNotNull(inserido.getCategoria(), "A categoria não foi associada.");
        Assertions.assertNotNull(inserido.getLocal(), "O local não foi associado.");
        Assertions.assertEquals("Dev Summit", inserido.getNome(), "O nome do evento não corresponde.");
    }

    @Test
    public void testUpdate() {
        Evento evento = new Evento();
        evento.setNome("Workshop");
        evento.setDataHora(LocalDateTime.now().plusDays(5));
        evento.setCapacidade(50);
        Evento eventoAtualizar = eventoRepository.save(evento);

        eventoAtualizar.setNome("Workshop Avançado");
        eventoAtualizar.setCapacidade(100);
        eventoAtualizar = eventoRepository.save(eventoAtualizar);

        Evento atualizado = eventoRepository.findById(eventoAtualizar.getId()).get();
        Assertions.assertEquals("Workshop Avançado", atualizado.getNome(), "O nome do evento não foi atualizado.");
        Assertions.assertEquals(100, atualizado.getCapacidade(), "A capacidade do evento não foi atualizada.");
    }

    @Test
    public void testDelete() {
        Evento evento = new Evento();
        evento.setNome("Palestra");
        evento.setDataHora(LocalDateTime.now().plusDays(1));
        Evento eventoDeletar = eventoRepository.save(evento);
        eventoRepository.delete(eventoDeletar);

        Evento deletado = eventoRepository.findById(evento.getId()).orElse(null);
        Assertions.assertNull(deletado, "O evento ainda existe no banco.");
    }

    @Test
    public void testListar() {
        Evento e1 = new Evento();
        e1.setNome("Evento A");
        e1.setDataHora(LocalDateTime.now().plusDays(1));
        eventoRepository.save(e1);

        Evento e2 = new Evento();
        e2.setNome("Evento B");
        e2.setDataHora(LocalDateTime.now().plusDays(2));
        eventoRepository.save(e2);

        long inicio = System.currentTimeMillis();
        List<Evento> eventos = eventoRepository.findAll();
        long fim = System.currentTimeMillis();

        Assertions.assertFalse(eventos.isEmpty(), "A consulta não retornou resultados.");
        Assertions.assertTrue((fim - inicio) < 300, "A consulta demorou mais de 0,3 segundos.");
    }

    @Test
    public void testFindByNome() {
        Evento evento = new Evento();
        evento.setNome("Dev Summit");
        evento.setDataHora(LocalDateTime.now().plusDays(10));
        eventoRepository.save(evento);

        List<Evento> encontrados = eventoRepository.findByNome("Dev Summit");
        Assertions.assertFalse(encontrados.isEmpty(), "Nenhum evento encontrado com o nome especificado.");
    }

    @Test
    public void testFindByCategoriaId() {
        Categoria categoria = new Categoria();
        categoria.setNome("Tecnologia");
        categoria = categoriaRepository.save(categoria);

        Evento evento = new Evento();
        evento.setNome("Tech Day");
        evento.setCategoria(categoria);
        evento.setDataHora(LocalDateTime.now());
        eventoRepository.save(evento);

        List<Evento> encontrados = eventoRepository.findByCategoriaId(categoria.getId());
        Assertions.assertFalse(encontrados.isEmpty(), "Nenhum evento encontrado para a categoria.");
        Assertions.assertEquals("Tech Day", encontrados.get(0).getNome(), "O evento retornado não corresponde.");
    }

    @Test
    public void testFindByLocalId() {
        Local local = new Local();
        local.setNome("Auditório");
        local.setCapacidade(100);
        local = localRepository.save(local);

        Evento evento = new Evento();
        evento.setNome("Evento no Auditório");
        evento.setLocal(local);
        evento.setDataHora(LocalDateTime.now());
        eventoRepository.save(evento);

        List<Evento> encontrados = eventoRepository.findByLocalId(local.getId());
        Assertions.assertFalse(encontrados.isEmpty(), "Nenhum evento encontrado para o local.");
        Assertions.assertEquals("Evento no Auditório", encontrados.get(0).getNome(), "O evento retornado não corresponde.");
    }

    @Test
    public void testFindByDataHoraAfter() {
        Evento eventoFuturo = new Evento();
        eventoFuturo.setNome("Evento Futuro");
        eventoFuturo.setDataHora(LocalDateTime.now().plusDays(30));
        eventoRepository.save(eventoFuturo);

        Evento eventoPassado = new Evento();
        eventoPassado.setNome("Evento Passado");
        eventoPassado.setDataHora(LocalDateTime.now().minusDays(30));
        eventoRepository.save(eventoPassado);

        List<Evento> futuros = eventoRepository.findByDataHoraAfter(LocalDateTime.now());
        Assertions.assertEquals(1, futuros.size(), "Deveria retornar apenas o evento futuro.");
        Assertions.assertEquals("Evento Futuro", futuros.get(0).getNome(), "O evento retornado não corresponde.");
    }

    @Test
    public void testBuscarPorNomeLike() {
        Evento evento = new Evento();
        evento.setNome("Dev Summit 2025");
        evento.setDataHora(LocalDateTime.now());
        eventoRepository.save(evento);

        List<Evento> encontrados = eventoRepository.buscarPorNomeLike("Dev");
        Assertions.assertFalse(encontrados.isEmpty(), "Nenhum evento encontrado com nome contendo 'Dev'.");
        Assertions.assertTrue(encontrados.get(0).getNome().contains("Dev"), "O nome não contém o texto buscado.");
    }

    @Test
    public void testFindByCapacidadeMin() {
        List<Evento> eventos = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            Evento e = new Evento();
            e.setNome("Evento " + i);
            e.setCapacidade(50 + i * 10);
            e.setDataHora(LocalDateTime.now());
            eventos.add(e);
        }
        eventoRepository.saveAll(eventos);

        List<Evento> encontrados = eventoRepository.findByCapacidadeMin(100, 5);
        Assertions.assertFalse(encontrados.isEmpty(), "Nenhum evento encontrado com capacidade >= 100.");
        Assertions.assertTrue(encontrados.size() <= 5, "Mais eventos que o limite retornados.");

        for (Evento e : encontrados) {
            Assertions.assertTrue(e.getCapacidade() >= 100, "Evento com capacidade menor que 100 foi retornado.");
        }
    }
}