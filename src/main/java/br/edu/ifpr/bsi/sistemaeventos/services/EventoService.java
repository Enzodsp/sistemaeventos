package br.edu.ifpr.bsi.sistemaeventos.services;

import br.edu.ifpr.bsi.sistemaeventos.exceptions.NotFoundException;
import br.edu.ifpr.bsi.sistemaeventos.mappers.EventoMapper;
import br.edu.ifpr.bsi.sistemaeventos.model.categoria.Categoria;
import br.edu.ifpr.bsi.sistemaeventos.model.evento.Evento;
import br.edu.ifpr.bsi.sistemaeventos.model.evento.EventoRequestDTO;
import br.edu.ifpr.bsi.sistemaeventos.model.evento.EventoResponseDTO;
import br.edu.ifpr.bsi.sistemaeventos.model.evento.StatusEvento;
import br.edu.ifpr.bsi.sistemaeventos.model.local.Local;
import br.edu.ifpr.bsi.sistemaeventos.model.usuario.Usuario;
import br.edu.ifpr.bsi.sistemaeventos.repositories.CategoriaRepository;
import br.edu.ifpr.bsi.sistemaeventos.repositories.EventoRepository;
import br.edu.ifpr.bsi.sistemaeventos.repositories.LocalRepository;
import br.edu.ifpr.bsi.sistemaeventos.repositories.UsuarioRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class EventoService {

    private static final Logger log = LoggerFactory.getLogger(EventoService.class);

    private static final String CLOUDINARY_PASTA_EVENTOS = "eventos";

    @Autowired
    private EventoRepository eventoRepository;

    @Autowired
    private CategoriaRepository categoriaRepository;

    @Autowired
    private LocalRepository localRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private EventoMapper eventoMapper;

    @Autowired
    private StorageService storageService;

    // ===== Leitura =====

    public Page<EventoResponseDTO> listar(Pageable pageable) {
        List<Evento> todos = eventoRepository.findAllWithRelationships();
        int start = (int) pageable.getOffset();
        int end = Math.min((start + pageable.getPageSize()), todos.size());
        List<EventoResponseDTO> pageContent = todos.subList(start, end).stream()
                .map(eventoMapper::entityToResponseDTO)
                .collect(Collectors.toList());
        return new PageImpl<>(pageContent, pageable, todos.size());
    }

    public Evento buscarEntidadePorId(Long id) {
        return eventoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Evento não encontrado para o id " + id));
    }

    public EventoResponseDTO buscarPorId(Long id) {
        return eventoMapper.entityToResponseDTO(buscarEntidadePorId(id));
    }

    // ===== Escrita =====

    /** Cria um novo evento. */
    @Transactional
    public EventoResponseDTO criar(EventoRequestDTO eventoRequestDTO) {
        Evento evento = eventoMapper.requestDTOToEntity(eventoRequestDTO);

        if (evento.getStatus() == null) {
            evento.setStatus(StatusEvento.RASCUNHO);
        }

        prepararRelacionamentos(eventoRequestDTO, evento);
        
        if (evento.getOrganizador() == null || evento.getOrganizador().getId() == null) {
            throw new br.edu.ifpr.bsi.sistemaeventos.exceptions.BadRequestException("Erro interno: O organizador do evento se perdeu durante o processamento. Tente preencher os campos manualmente.");
        }

        return eventoMapper.entityToResponseDTO(eventoRepository.save(evento));
    }

    @Transactional
    public EventoResponseDTO atualizar(Long id, EventoRequestDTO eventoRequestDTO) {
        Evento eventoExistente = buscarEntidadePorId(id);

        eventoMapper.updateEntityFromDTO(eventoRequestDTO, eventoExistente);

        if (eventoRequestDTO.status() != null) {
            eventoExistente.setStatus(eventoRequestDTO.status());
        }

        prepararRelacionamentos(eventoRequestDTO, eventoExistente);
        return eventoMapper.entityToResponseDTO(eventoRepository.save(eventoExistente));
    }

    @Transactional
    public void deletar(Long id) {
        buscarEntidadePorId(id);
        eventoRepository.deleteById(id);
    }

    // ===== Upload de Banner ====

    /** Faz upload ou substituição do banner de um evento no Cloudinary. */
    @Transactional
    public EventoResponseDTO uploadBanner(Long id, MultipartFile banner) {
        storageService.validarArquivoDeImagem(banner);
        Evento evento = buscarEntidadePorId(id);
        String publicId = "evento_" + id;
        String bannerUrl = storageService.upload(CLOUDINARY_PASTA_EVENTOS, banner, publicId);
        evento.setBannerUrl(bannerUrl);
        log.info("Banner do evento {} atualizado: {}", id, bannerUrl);
        return eventoMapper.entityToResponseDTO(eventoRepository.save(evento));
    }

    // ===== Mudança de Status =====

    /** Atualiza o status do ciclo de vida de um evento. */
    @Transactional
    public EventoResponseDTO atualizarStatus(Long id, StatusEvento status) {
        Evento evento = buscarEntidadePorId(id);
        StatusEvento statusAnterior = evento.getStatus();
        evento.setStatus(status);
        log.info("Status do evento {} alterado: {} → {}", id, statusAnterior, status);
        return eventoMapper.entityToResponseDTO(eventoRepository.save(evento));
    }

    // ===== Busca com filtros =====

    public Page<EventoResponseDTO> buscar(Long id, String nome, Long categoriaId, Long localId,
                                          Long organizadorId, LocalDateTime dataMin,
                                          Integer capacidadeMin, Pageable pageable) {
        if (id != null) {
            EventoResponseDTO dto = buscarPorId(id);
            return new PageImpl<>(List.of(dto), pageable, 1);
        }

        return eventoRepository.buscarComFiltrosPaginado(
                        nome, categoriaId, localId, organizadorId, dataMin, capacidadeMin, pageable)
                .map(eventoMapper::entityToResponseDTO);
    }

    public List<EventoResponseDTO> buscarPorNome(String nome) {
        return eventoMapper.entityListToResponseDTOList(eventoRepository.findByNome(nome));
    }

    public List<EventoResponseDTO> buscarPorCategoria(Long categoriaId) {
        return eventoMapper.entityListToResponseDTOList(eventoRepository.findByCategoriaId(categoriaId));
    }

    public List<EventoResponseDTO> buscarPorLocal(Long localId) {
        return eventoMapper.entityListToResponseDTOList(eventoRepository.findByLocalId(localId));
    }

    public List<EventoResponseDTO> buscarEventosAposData(LocalDateTime data) {
        return eventoMapper.entityListToResponseDTOList(eventoRepository.findByDataHoraAfter(data));
    }

    public List<EventoResponseDTO> buscarPorNomeContendo(String nome) {
        return eventoMapper.entityListToResponseDTOList(eventoRepository.buscarPorNomeLike(nome));
    }

    public List<EventoResponseDTO> buscarPorCapacidadeMinima(Integer capacidade, int limit) {
        return eventoMapper.entityListToResponseDTOList(
                eventoRepository.findByCapacidadeMin(capacidade, limit));
    }

    // ===== Auxiliares privados =====

    private void prepararRelacionamentos(EventoRequestDTO eventoRequestDTO, Evento evento) {
        Usuario organizador = usuarioRepository.findById(eventoRequestDTO.organizadorId())
                .orElseThrow(() -> new NotFoundException(
                        "Usuário organizador não encontrado para o id " + eventoRequestDTO.organizadorId()));
        evento.setOrganizador(organizador);

        if (eventoRequestDTO.categoriaId() != null) {
            Categoria categoria = categoriaRepository.findById(eventoRequestDTO.categoriaId())
                    .orElseThrow(() -> new NotFoundException(
                            "Categoria não encontrada para o id " + eventoRequestDTO.categoriaId()));
            evento.setCategoria(categoria);
        }

        if (eventoRequestDTO.localId() != null) {
            Local local = localRepository.findById(eventoRequestDTO.localId())
                    .orElseThrow(() -> new NotFoundException(
                            "Local não encontrado para o id " + eventoRequestDTO.localId()));
            evento.setLocal(local);
        }
    }
}
