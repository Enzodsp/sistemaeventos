package br.edu.ifpr.bsi.sistemaeventos.services;

import br.edu.ifpr.bsi.sistemaeventos.exceptions.BadRequestException;
import br.edu.ifpr.bsi.sistemaeventos.exceptions.NotFoundException;
import br.edu.ifpr.bsi.sistemaeventos.mappers.EventoMapper;
import br.edu.ifpr.bsi.sistemaeventos.model.categoria.Categoria;
import br.edu.ifpr.bsi.sistemaeventos.model.evento.Evento;
import br.edu.ifpr.bsi.sistemaeventos.model.evento.EventoRequestDTO;
import br.edu.ifpr.bsi.sistemaeventos.model.evento.EventoResponseDTO;
import br.edu.ifpr.bsi.sistemaeventos.model.local.Local;
import br.edu.ifpr.bsi.sistemaeventos.model.usuario.Usuario;
import br.edu.ifpr.bsi.sistemaeventos.repositories.CategoriaRepository;
import br.edu.ifpr.bsi.sistemaeventos.repositories.EventoRepository;
import br.edu.ifpr.bsi.sistemaeventos.repositories.LocalRepository;
import br.edu.ifpr.bsi.sistemaeventos.repositories.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class EventoService {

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

    public List<EventoResponseDTO> listar() {
        return eventoMapper.entityListToResponseDTOList(eventoRepository.findAll());
    }

    public Evento buscarEntidadePorId(Long id) {
        return eventoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Evento não encontrado para o id " + id));
    }

    public EventoResponseDTO buscarPorId(Long id) {
        return eventoMapper.entityToResponseDTO(buscarEntidadePorId(id));
    }

    public EventoResponseDTO criar(EventoRequestDTO eventoRequestDTO) {
        Evento evento = eventoMapper.requestDTOToEntity(eventoRequestDTO);
        validarEvento(eventoRequestDTO, evento);
        prepararRelacionamentos(eventoRequestDTO, evento);
        return eventoMapper.entityToResponseDTO(eventoRepository.save(evento));
    }

    public EventoResponseDTO atualizar(Long id, EventoRequestDTO eventoRequestDTO) {
        Evento eventoExistente = buscarEntidadePorId(id);
        Evento eventoAtualizado = eventoMapper.requestDTOToEntity(eventoRequestDTO);
        validarEvento(eventoRequestDTO, eventoAtualizado);
        prepararRelacionamentos(eventoRequestDTO, eventoAtualizado);

        eventoExistente.setNome(eventoAtualizado.getNome());
        eventoExistente.setDescricao(eventoAtualizado.getDescricao());
        eventoExistente.setDataHora(eventoAtualizado.getDataHora());
        eventoExistente.setCapacidade(eventoAtualizado.getCapacidade());
        eventoExistente.setCategoria(eventoAtualizado.getCategoria());
        eventoExistente.setLocal(eventoAtualizado.getLocal());
        eventoExistente.setOrganizador(eventoAtualizado.getOrganizador());
        return eventoMapper.entityToResponseDTO(eventoRepository.save(eventoExistente));
    }

    public void deletar(Long id) {
        buscarEntidadePorId(id);
        eventoRepository.deleteById(id);
    }

    public List<EventoResponseDTO> buscar(Long id, String nome, Long categoriaId, Long localId, Long organizadorId,
                                          LocalDateTime dataMin, Integer capacidadeMin, Integer limit) {
        if (id != null) {
            return List.of(buscarPorId(id));
        }

        List<Evento> resultados = eventoRepository.buscarComFiltros(nome, categoriaId, localId, organizadorId, dataMin, capacidadeMin);
        if (limit != null && limit > 0 && resultados.size() > limit) {
            resultados = resultados.subList(0, limit);
        }
        return eventoMapper.entityListToResponseDTOList(resultados);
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
        return eventoMapper.entityListToResponseDTOList(eventoRepository.findByCapacidadeMin(capacidade, limit));
    }

    private void validarEvento(EventoRequestDTO eventoRequestDTO, Evento evento) {
        if (evento.getNome() == null || evento.getNome().isBlank()) {
            throw new BadRequestException("O nome do evento é obrigatório.");
        }
        if (evento.getDataHora() == null) {
            throw new BadRequestException("A data e hora do evento são obrigatórias.");
        }
        if (!evento.getDataHora().isAfter(LocalDateTime.now())) {
            throw new BadRequestException("A data do evento deve ser futura.");
        }
        if (evento.getCapacidade() == null || evento.getCapacidade() <= 0) {
            throw new BadRequestException("A capacidade do evento deve ser maior que zero.");
        }
        if (eventoRequestDTO.organizadorId() == null) {
            throw new BadRequestException("O evento deve possuir um usuário organizador.");
        }
    }

    private void prepararRelacionamentos(EventoRequestDTO eventoRequestDTO, Evento evento) {
        Usuario organizador = usuarioRepository.findById(eventoRequestDTO.organizadorId())
                .orElseThrow(() -> new NotFoundException("Usuário organizador não encontrado para o id " + eventoRequestDTO.organizadorId()));
        evento.setOrganizador(organizador);

        if (eventoRequestDTO.categoriaId() != null) {
            Categoria categoria = categoriaRepository.findById(eventoRequestDTO.categoriaId())
                    .orElseThrow(() -> new NotFoundException("Categoria não encontrada para o id " + eventoRequestDTO.categoriaId()));
            evento.setCategoria(categoria);
        }

        if (eventoRequestDTO.localId() != null) {
            Local local = localRepository.findById(eventoRequestDTO.localId())
                    .orElseThrow(() -> new NotFoundException("Local não encontrado para o id " + eventoRequestDTO.localId()));
            evento.setLocal(local);
        }
    }
}
