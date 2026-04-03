package br.edu.ifpr.bsi.sistemaeventos.services;

import br.edu.ifpr.bsi.sistemaeventos.model.evento.Evento;
import br.edu.ifpr.bsi.sistemaeventos.repositories.EventoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class EventoService {

    @Autowired
    private EventoRepository eventoRepository;

    public List<Evento> listar() {
        return eventoRepository.findAll();
    }

    public Optional<Evento> buscarPorId(Long id) {
        return eventoRepository.findById(id);
    }

    public Evento criar(Evento evento) {
        if (evento.getDataHora() != null && evento.getDataHora().isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("A data do evento deve ser futura.");
        }
        return eventoRepository.save(evento);
    }

    public Evento atualizar(Long id, Evento eventoAtualizado) {
        if (!eventoRepository.existsById(id)) {
            return null;
        }
        eventoAtualizado.setId(id);
        if (eventoAtualizado.getDataHora() != null && eventoAtualizado.getDataHora().isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("A data do evento deve ser futura.");
        }
        return eventoRepository.save(eventoAtualizado);
    }

    public boolean deletar(Long id) {
        if (eventoRepository.existsById(id)) {
            eventoRepository.deleteById(id);
            return true;
        }
        return false;
    }

    //Métodos de consulta adicionais
    public List<Evento> buscarPorNome(String nome) {
        return eventoRepository.findByNome(nome);
    }

    public List<Evento> buscarPorCategoria(Long categoriaId) {
        return eventoRepository.findByCategoriaId(categoriaId);
    }

    public List<Evento> buscarPorLocal(Long localId) {
        return eventoRepository.findByLocalId(localId);
    }

    public List<Evento> buscarEventosAposData(LocalDateTime data) {
        return eventoRepository.findByDataHoraAfter(data);
    }

    public List<Evento> buscarPorNomeContendo(String nome) {
        return eventoRepository.buscarPorNomeLike(nome);
    }

    public List<Evento> buscarPorCapacidadeMinima(Integer capacidade, int limit) {
        return eventoRepository.findByCapacidadeMin(capacidade, limit);
    }
}