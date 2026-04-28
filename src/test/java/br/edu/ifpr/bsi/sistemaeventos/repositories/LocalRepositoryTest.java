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
    void testInsertAndFindAll() {
        Local local = TestDataFactory.local();
        localRepository.save(local);

        List<Local> locais = localRepository.findAll();
        Assertions.assertFalse(locais.isEmpty());
        Assertions.assertNotNull(locais.get(0).getEndereco());
        Assertions.assertEquals("Curitiba", locais.get(0).getEndereco().getCidade());
    }
}
