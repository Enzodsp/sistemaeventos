package br.edu.ifpr.bsi.sistemaeventos.repositories;

import br.edu.ifpr.bsi.sistemaeventos.model.categoria.Categoria;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
@Transactional
class CategoriaRepositoryTest {

    @Autowired
    private CategoriaRepository categoriaRepository;

    @Test
    public void testInsert() {
        Categoria categoria = new Categoria();
        categoria.setNome("Conferência");
        categoria.setDescricao("Evento de tecnologia");
        categoria = categoriaRepository.save(categoria);

        Categoria inserida = categoriaRepository.findById(categoria.getId()).orElse(null);
        Assertions.assertNotNull(inserida, "A categoria não foi inserida.");
        Assertions.assertEquals("Conferência", inserida.getNome(), "O nome da categoria não corresponde.");
    }

    @Test
    public void testUpdate() {
        Categoria categoria = new Categoria();
        categoria.setNome("Workshop");
        categoria.setDescricao("Treinamento prático");
        Categoria categoriaAtualizar = categoriaRepository.save(categoria);

        categoriaAtualizar.setNome("Workshop Avançado");
        categoriaAtualizar = categoriaRepository.save(categoriaAtualizar);

        Categoria atualizada = categoriaRepository.findById(categoriaAtualizar.getId()).get();
        Assertions.assertEquals("Workshop Avançado", atualizada.getNome(), "O nome da categoria não foi atualizado.");
    }

    @Test
    public void testDelete() {
        Categoria categoria = new Categoria();
        categoria.setNome("Palestra");
        categoria.setDescricao("Apresentação");
        Categoria categoriaDeletar = categoriaRepository.save(categoria);
        categoriaRepository.delete(categoriaDeletar);

        Categoria deletada = categoriaRepository.findById(categoria.getId()).orElse(null);
        Assertions.assertNull(deletada, "A categoria ainda existe no banco.");
    }

    @Test
    public void testListar() {
        Categoria c1 = new Categoria();
        c1.setNome("Categoria A");
        categoriaRepository.save(c1);

        Categoria c2 = new Categoria();
        c2.setNome("Categoria B");
        categoriaRepository.save(c2);

        long inicio = System.currentTimeMillis();
        List<Categoria> categorias = categoriaRepository.findAll();
        long fim = System.currentTimeMillis();

        Assertions.assertFalse(categorias.isEmpty(), "A consulta não retornou resultados.");
        Assertions.assertTrue((fim - inicio) < 300, "A consulta demorou mais de 0,3 segundos.");
    }

    @Test
    public void testFindByNome() {
        Categoria categoria = new Categoria();
        categoria.setNome("Conferência");
        categoriaRepository.save(categoria);

        List<Categoria> encontradas = categoriaRepository.findByNome("Conferência");
        Assertions.assertFalse(encontradas.isEmpty(), "Nenhuma categoria encontrada com o nome especificado.");
        Assertions.assertEquals("Conferência", encontradas.get(0).getNome(), "O nome da categoria não corresponde.");
    }
}