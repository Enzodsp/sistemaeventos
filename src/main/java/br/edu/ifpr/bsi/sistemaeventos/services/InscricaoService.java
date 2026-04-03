package br.edu.ifpr.bsi.sistemaeventos.services;


import br.edu.ifpr.bsi.sistemaeventos.model.evento.Evento;
import br.edu.ifpr.bsi.sistemaeventos.model.inscricao.Inscricao;
import br.edu.ifpr.bsi.sistemaeventos.model.participante.Participante;
import br.edu.ifpr.bsi.sistemaeventos.repositories.EventoRepository;
import br.edu.ifpr.bsi.sistemaeventos.repositories.InscricaoRepository;
import br.edu.ifpr.bsi.sistemaeventos.repositories.ParticipanteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class InscricaoService {

    @Autowired
    private InscricaoRepository inscricaoRepository;

    @Autowired
    private EventoRepository eventoRepository;

    @Autowired
    private ParticipanteRepository participanteRepository;

    public List<Inscricao> listar() {
        return inscricaoRepository.findAll();
    }

    public Optional<Inscricao> buscarPorId(Long id) {
        return inscricaoRepository.findById(id);
    }

    public Inscricao criar(Inscricao inscricao) {
        //Verificar se participante existe
        Optional<Participante> participanteOpt = participanteRepository.findById(inscricao.getParticipante().getId());
        if (participanteOpt.isEmpty()) {
            throw new IllegalArgumentException("Participante não encontrado.");
        }

        //Verificar se evento existe
        Optional<Evento> eventoOpt = eventoRepository.findById(inscricao.getEvento().getId());
        if (eventoOpt.isEmpty()) {
            throw new IllegalArgumentException("Evento não encontrado.");
        }

        Evento evento = eventoOpt.get();
        Participante participante = participanteOpt.get();

        //Verificar se evento já ocorreu
        if (evento.getDataHora().isBefore(LocalDateTime.now())) {
            throw new IllegalStateException("Evento já ocorreu, não é possível inscrever.");
        }

        //Verificar se participante já está inscrito
        if (inscricaoRepository.existsByEventoIdAndParticipanteId(evento.getId(), participante.getId())) {
            throw new IllegalStateException("Participante já está inscrito neste evento.");
        }

        //Verificar capacidade do evento
        long inscritosAtuais = inscricaoRepository.findByEventoId(evento.getId()).size();
        if (inscritosAtuais >= evento.getCapacidade()) {
            throw new IllegalStateException("Evento lotado. Não é possível realizar inscrição.");
        }

        inscricao.setEvento(evento);
        inscricao.setParticipante(participante);
        inscricao.setDataInscricao(LocalDateTime.now());
        inscricao.setStatus("PENDENTE");

        return inscricaoRepository.save(inscricao);
    }

    public Inscricao atualizarStatus(Long id, String novoStatus) {
        Optional<Inscricao> inscricaoOpt = inscricaoRepository.findById(id);
        if (inscricaoOpt.isEmpty()) {
            return null;
        }
        Inscricao inscricao = inscricaoOpt.get();
        inscricao.setStatus(novoStatus);
        return inscricaoRepository.save(inscricao);
    }

    public boolean deletar(Long id) {
        if (inscricaoRepository.existsById(id)) {
            inscricaoRepository.deleteById(id);
            return true;
        }
        return false;
    }

    //Métodos de consulta
    public List<Inscricao> buscarPorEvento(Long eventoId) {
        return inscricaoRepository.findByEventoId(eventoId);
    }

    public List<Inscricao> buscarPorParticipante(Long participanteId) {
        return inscricaoRepository.findByParticipanteId(participanteId);
    }

    public List<Inscricao> buscarPorStatus(String status) {
        return inscricaoRepository.findAllByStatus(status);
    }

    public boolean isParticipanteInscrito(Long eventoId, Long participanteId) {
        return inscricaoRepository.existsByEventoIdAndParticipanteId(eventoId, participanteId);
    }

}

