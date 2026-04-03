package br.edu.ifpr.bsi.sistemaeventos.repositories;

import br.edu.ifpr.bsi.sistemaeventos.model.local.Local;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
@Transactional
class LocalRepositoryTest {

    @Autowired
    private LocalRepository localRepository;

    @Test
    public void testInsert() {
        Local local = new Local();
        local.setNome("Centro de Convenções");
        local.setEndereco("Av. Paulista, 1000");
        local.setCapacidade(500);
        local = localRepository.save(local);

        Local inserido = localRepository.findById(local.getId()).orElse(null);
        Assertions.assertNotNull(inserido, "O local não foi inserido.");
        Assertions.assertEquals("Centro de Convenções", inserido.getNome(), "O nome do local não corresponde.");
    }

    @Test
    public void testUpdate() {
        Local local = new Local();
        local.setNome("Auditório");
        local.setEndereco("Rua das Flores, 123");
        local.setCapacidade(100);
        Local localAtualizar = localRepository.save(local);

        localAtualizar.setCapacidade(200);
        localAtualizar = localRepository.save(localAtualizar);

        Local atualizado = localRepository.findById(localAtualizar.getId()).get();
        Assertions.assertEquals(200, atualizado.getCapacidade(), "A capacidade do local não foi atualizada.");
    }

    @Test
    public void testDelete() {
        Local local = new Local();
        local.setNome("Teatro");
        local.setEndereco("Centro");
        local.setCapacidade(300);
        Local localDeletar = localRepository.save(local);
        localRepository.delete(localDeletar);

        Local deletado = localRepository.findById(local.getId()).orElse(null);
        Assertions.assertNull(deletado, "O local ainda existe no banco.");
    }

    @Test
    public void testListar() {
        Local l1 = new Local();
        l1.setNome("Local A");
        localRepository.save(l1);

        Local l2 = new Local();
        l2.setNome("Local B");
        localRepository.save(l2);

        long inicio = System.currentTimeMillis();
        List<Local> locais = localRepository.findAll();
        long fim = System.currentTimeMillis();

        Assertions.assertFalse(locais.isEmpty(), "A consulta não retornou resultados.");
        Assertions.assertTrue((fim - inicio) < 300, "A consulta demorou mais de 0,3 segundos.");
    }
}