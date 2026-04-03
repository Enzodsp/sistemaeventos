package br.edu.ifpr.bsi.sistemaeventos.services;

import br.edu.ifpr.bsi.sistemaeventos.model.local.Local;
import br.edu.ifpr.bsi.sistemaeventos.repositories.LocalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class LocalService {

    @Autowired
    private LocalRepository localRepository;

    public List<Local> listar() {
        return localRepository.findAll();
    }

    public Optional<Local> buscarPorId(Long id) {
        return localRepository.findById(id);
    }

    public Local criar(Local local) {
        return localRepository.save(local);
    }

    public Local atualizar(Long id, Local localAtualizado) {
        if (localRepository.existsById(id)) {
            localAtualizado.setId(id);
            return localRepository.save(localAtualizado);
        }
        return null;
    }

    public boolean deletar(Long id) {
        if (localRepository.existsById(id)) {
            localRepository.deleteById(id);
            return true;
        }
        return false;
    }
}