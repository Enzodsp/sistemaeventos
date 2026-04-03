package br.edu.ifpr.bsi.sistemaeventos.repositories;

import br.edu.ifpr.bsi.sistemaeventos.model.local.Local;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface LocalRepository extends JpaRepository<Local, Long> {

    // Método derivado para buscar por nome
    List<Local> findByNome(String nome);

    // Método derivado para buscar por capacidade
    List<Local> findByCapacidade(Integer capacidade);
}