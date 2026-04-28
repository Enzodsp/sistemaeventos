package br.edu.ifpr.bsi.sistemaeventos.services;

import br.edu.ifpr.bsi.sistemaeventos.exceptions.BadRequestException;
import br.edu.ifpr.bsi.sistemaeventos.exceptions.NotFoundException;
import br.edu.ifpr.bsi.sistemaeventos.mappers.InscricaoMapper;
import br.edu.ifpr.bsi.sistemaeventos.model.evento.Evento;
import br.edu.ifpr.bsi.sistemaeventos.model.inscricao.Inscricao;
import br.edu.ifpr.bsi.sistemaeventos.model.inscricao.InscricaoRequestDTO;
import br.edu.ifpr.bsi.sistemaeventos.model.inscricao.InscricaoResponseDTO;
import br.edu.ifpr.bsi.sistemaeventos.model.participante.Participante;
import br.edu.ifpr.bsi.sistemaeventos.repositories.EventoRepository;
import br.edu.ifpr.bsi.sistemaeventos.repositories.InscricaoRepository;
import br.edu.ifpr.bsi.sistemaeventos.repositories.ParticipanteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class InscricaoService {

    @Autowired
    private InscricaoRepository inscricaoRepository;

    @Autowired
    private EventoRepository eventoRepository;

    @Autowired
    private ParticipanteRepository participanteRepository;

    @Autowired
    private InscricaoMapper inscricaoMapper;

    public List<InscricaoResponseDTO> listar() {
        return inscricaoMapper.entityListToResponseDTOList(inscricaoRepository.findAll());
    }

    public Inscricao buscarEntidadePorId(Long id) {
        return inscricaoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Inscrição não encontrada para o id " + id));
    }

    public InscricaoResponseDTO buscarPorId(Long id) {
        return inscricaoMapper.entityToResponseDTO(buscarEntidadePorId(id));
    }

    public InscricaoResponseDTO criar(InscricaoRequestDTO inscricaoRequestDTO) {
        if (inscricaoRequestDTO.participanteId() == null) {
            throw new BadRequestException("O participante da inscrição é obrigatório.");
        }
        if (inscricaoRequestDTO.eventoId() == null) {
            throw new BadRequestException("O evento da inscrição é obrigatório.");
        }

        Participante participante = participanteRepository.findById(inscricaoRequestDTO.participanteId())
                .orElseThrow(() -> new NotFoundException("Participante não encontrado para o id " + inscricaoRequestDTO.participanteId()));
        Evento evento = eventoRepository.findById(inscricaoRequestDTO.eventoId())
                .orElseThrow(() -> new NotFoundException("Evento não encontrado para o id " + inscricaoRequestDTO.eventoId()));

        if (!evento.getDataHora().isAfter(LocalDateTime.now())) {
            throw new BadRequestException("Evento já ocorreu, não é possível realizar inscrição.");
        }

        if (inscricaoRepository.existsByEventoIdAndParticipanteId(evento.getId(), participante.getId())) {
            throw new BadRequestException("Participante já está inscrito neste evento.");
        }

        long inscritosAtuais = inscricaoRepository.findByEventoId(evento.getId()).size();
        if (evento.getCapacidade() != null && inscritosAtuais >= evento.getCapacidade()) {
            throw new BadRequestException("Evento lotado. Não é possível realizar inscrição.");
        }

        Inscricao inscricao = inscricaoMapper.requestDTOToEntity(inscricaoRequestDTO);
        inscricao.setEvento(evento);
        inscricao.setParticipante(participante);
        if (inscricao.getStatus() == null || inscricao.getStatus().isBlank()) {
            inscricao.setStatus("PENDENTE");
        }

        return inscricaoMapper.entityToResponseDTO(inscricaoRepository.save(inscricao));
    }

    public InscricaoResponseDTO atualizarStatus(Long id, String novoStatus) {
        if (novoStatus == null || novoStatus.isBlank()) {
            throw new BadRequestException("O status da inscrição é obrigatório.");
        }
        Inscricao inscricao = buscarEntidadePorId(id);
        inscricao.setStatus(novoStatus);
        return inscricaoMapper.entityToResponseDTO(inscricaoRepository.save(inscricao));
    }

    public void deletar(Long id) {
        buscarEntidadePorId(id);
        inscricaoRepository.deleteById(id);
    }

    public List<InscricaoResponseDTO> buscarPorEvento(Long eventoId) {
        return inscricaoMapper.entityListToResponseDTOList(inscricaoRepository.findByEventoId(eventoId));
    }

    public List<InscricaoResponseDTO> buscarPorParticipante(Long participanteId) {
        return inscricaoMapper.entityListToResponseDTOList(inscricaoRepository.findByParticipanteId(participanteId));
    }

    public List<InscricaoResponseDTO> buscarPorStatus(String status) {
        return inscricaoMapper.entityListToResponseDTOList(inscricaoRepository.findAllByStatus(status));
    }

    public boolean isParticipanteInscrito(Long eventoId, Long participanteId) {
        return inscricaoRepository.existsByEventoIdAndParticipanteId(eventoId, participanteId);
    }
}
