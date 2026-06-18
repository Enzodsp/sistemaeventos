package br.edu.ifpr.bsi.sistemaeventos.services;

import br.edu.ifpr.bsi.sistemaeventos.exceptions.BadRequestException;
import br.edu.ifpr.bsi.sistemaeventos.exceptions.NotFoundException;
import br.edu.ifpr.bsi.sistemaeventos.mappers.InscricaoMapper;
import br.edu.ifpr.bsi.sistemaeventos.model.evento.Evento;
import br.edu.ifpr.bsi.sistemaeventos.model.inscricao.Inscricao;
import br.edu.ifpr.bsi.sistemaeventos.model.inscricao.InscricaoRequestDTO;
import br.edu.ifpr.bsi.sistemaeventos.model.inscricao.InscricaoResponseDTO;
import br.edu.ifpr.bsi.sistemaeventos.model.inscricao.StatusInscricao;
import br.edu.ifpr.bsi.sistemaeventos.model.usuario.Role;
import br.edu.ifpr.bsi.sistemaeventos.model.usuario.Usuario;
import br.edu.ifpr.bsi.sistemaeventos.repositories.EventoRepository;
import br.edu.ifpr.bsi.sistemaeventos.repositories.InscricaoRepository;
import br.edu.ifpr.bsi.sistemaeventos.repositories.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class InscricaoService {

    @Autowired
    private InscricaoRepository inscricaoRepository;

    @Autowired
    private EventoRepository eventoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private InscricaoMapper inscricaoMapper;

    // ===== Leitura =====

    public Page<InscricaoResponseDTO> listar(Pageable pageable) {
        return inscricaoRepository.findAll(pageable).map(inscricaoMapper::entityToResponseDTO);
    }

    public Inscricao buscarEntidadePorId(Long id) {
        return inscricaoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Inscrição não encontrada para o id " + id));
    }

    public InscricaoResponseDTO buscarPorId(Long id) {
        return inscricaoMapper.entityToResponseDTO(buscarEntidadePorId(id));
    }

    // ===== Escrita =====

    /** Cria uma nova inscrição. */
    @Transactional
    public InscricaoResponseDTO criar(InscricaoRequestDTO inscricaoRequestDTO) {
        Usuario usuario = usuarioRepository.findById(inscricaoRequestDTO.participanteId())
                .orElseThrow(() -> new NotFoundException(
                        "Usuário não encontrado para o id " + inscricaoRequestDTO.participanteId()));

        if (usuario.getRole() != Role.PARTICIPANTE) {
            throw new BadRequestException(
                    "Apenas usuários com perfil PARTICIPANTE podem se inscrever em eventos.");
        }

        Evento evento = eventoRepository.findById(inscricaoRequestDTO.eventoId())
                .orElseThrow(() -> new NotFoundException(
                        "Evento não encontrado para o id " + inscricaoRequestDTO.eventoId()));

        // Regra: evento não pode ter ocorrido
        if (!evento.getDataHora().isAfter(LocalDateTime.now())) {
            throw new BadRequestException("Evento já ocorreu. Não é possível realizar inscrição.");
        }

        // Regra: sem inscrição duplicada
        if (inscricaoRepository.existsByEventoIdAndUsuarioId(evento.getId(), usuario.getId())) {
            throw new BadRequestException("Usuário já está inscrito neste evento.");
        }

        // Regra: capacidade
        if (evento.getCapacidade() != null) {
            long inscritosAtuais = inscricaoRepository.countByEventoId(evento.getId());
            if (inscritosAtuais >= evento.getCapacidade()) {
                throw new BadRequestException("Evento lotado. Não é possível realizar inscrição.");
            }
        }

        Inscricao inscricao = new Inscricao();
        inscricao.setEvento(evento);
        inscricao.setUsuario(usuario);
        inscricao.setStatus(
                inscricaoRequestDTO.status() != null
                        ? inscricaoRequestDTO.status()
                        : StatusInscricao.PENDENTE
        );

        return inscricaoMapper.entityToResponseDTO(inscricaoRepository.save(inscricao));
    }

    /** Atualiza o status de uma inscrição (confirmar, rejeitar, cancelar).  */
    @Transactional
    public InscricaoResponseDTO atualizarStatus(Long id, StatusInscricao novoStatus) {
        Inscricao inscricao = buscarEntidadePorId(id);
        inscricao.setStatus(novoStatus);
        return inscricaoMapper.entityToResponseDTO(inscricaoRepository.save(inscricao));
    }

    @Transactional
    public void deletar(Long id) {
        buscarEntidadePorId(id); // valida existência
        inscricaoRepository.deleteById(id);
    }

    // ===== Buscas =====

    public Page<InscricaoResponseDTO> buscarPorEvento(Long eventoId, Pageable pageable) {
        return inscricaoRepository.findByEventoId(eventoId, pageable)
                .map(inscricaoMapper::entityToResponseDTO);
    }

    /**  Busca inscrições por usuário */
    public Page<InscricaoResponseDTO> buscarPorParticipante(Long participanteId, Pageable pageable) {
        return inscricaoRepository.findByUsuarioId(participanteId, pageable)
                .map(inscricaoMapper::entityToResponseDTO);
    }

    public Page<InscricaoResponseDTO> buscarPorStatus(StatusInscricao status, Pageable pageable) {
        return inscricaoRepository.findAllByStatus(status, pageable)
                .map(inscricaoMapper::entityToResponseDTO);
    }

    /** Verifica se um usuário já está inscrito em um evento. */
    public boolean isParticipanteInscrito(Long eventoId, Long participanteId) {
        return inscricaoRepository.existsByEventoIdAndUsuarioId(eventoId, participanteId);
    }
}
