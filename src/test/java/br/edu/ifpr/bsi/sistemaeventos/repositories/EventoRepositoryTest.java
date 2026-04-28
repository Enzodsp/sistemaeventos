package br.edu.ifpr.bsi.sistemaeventos.repositories;

import br.edu.ifpr.bsi.sistemaeventos.model.categoria.Categoria;
import br.edu.ifpr.bsi.sistemaeventos.model.evento.Evento;
import br.edu.ifpr.bsi.sistemaeventos.model.local.Local;
import br.edu.ifpr.bsi.sistemaeventos.model.usuario.Usuario;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;
import java.util.List;

@SpringBootTest
@Transactional
class EventoRepositoryTest {

    @Autowired private EventoRepository eventoRepository;
    @Autowired private CategoriaRepository categoriaRepository;
    @Autowired private LocalRepository localRepository;
    @Autowired private UsuarioRepository usuarioRepository;

    @Test
    void testBuscarComFiltros() {
        Categoria categoria = categoriaRepository.save(TestDataFactory.categoria("Tecnologia"));
        Local local = localRepository.save(TestDataFactory.local());
        Usuario usuario = usuarioRepository.save(TestDataFactory.usuario());

        Evento evento = eventoRepository.save(TestDataFactory.evento(categoria, local, usuario, "Dev Summit"));

        List<Evento> encontrados = eventoRepository.buscarComFiltros("Dev", categoria.getId(), local.getId(), usuario.getId(), LocalDateTime.now(), 50);
        Assertions.assertFalse(encontrados.isEmpty());
        Assertions.assertEquals(evento.getId(), encontrados.get(0).getId());
    }
}
