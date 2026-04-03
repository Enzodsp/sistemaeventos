package br.edu.ifpr.bsi.sistemaeventos.services;

import br.edu.ifpr.bsi.sistemaeventos.model.participante.Participante;
import br.edu.ifpr.bsi.sistemaeventos.repositories.ParticipanteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ParticipanteService {

    @Autowired
    private ParticipanteRepository participanteRepository;

    public List<Participante> listar() {
        return participanteRepository.findAll();
    }

    public Optional<Participante> buscarPorId(Long id) {
        return participanteRepository.findById(id);
    }

    public Participante criar(Participante participante) {
        return participanteRepository.save(participante);
    }

    public Participante atualizar(Long id, Participante participanteAtualizado) {
        if (participanteRepository.existsById(id)) {
            participanteAtualizado.setId(id);
            return participanteRepository.save(participanteAtualizado);
        }
        return null;
    }

    public boolean deletar(Long id) {
        if (participanteRepository.existsById(id)) {
            participanteRepository.deleteById(id);
            return true;
        }
        return false;
    }

    //Métodos de busca adicionais
    public List<Participante> buscarPorNome(String nome) {
        return participanteRepository.findByNome(nome);
    }

    public List<Participante> buscarPorCpf(String cpf) {
        return participanteRepository.findByCpf(cpf);
    }

    public List<Participante> buscarPorEmail(String email) {
        return participanteRepository.findByEmail(email);
    }

    public List<Participante> buscarPorNomeContendo(String nome) {
        return participanteRepository.getAllByNomeLike(nome);
    }

    public List<Participante> buscarParticipantesPorEvento(Long eventoId) {
        return participanteRepository.findParticipantesPorEvento(eventoId);
    }
}