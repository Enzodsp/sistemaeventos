package br.edu.ifpr.bsi.sistemaeventos.mappers;

import br.edu.ifpr.bsi.sistemaeventos.model.evento.Evento;
import br.edu.ifpr.bsi.sistemaeventos.model.evento.EventoRequestDTO;
import br.edu.ifpr.bsi.sistemaeventos.model.evento.EventoResponseDTO;
import br.edu.ifpr.bsi.sistemaeventos.model.evento.EventoSummaryDTO;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

@Mapper(componentModel = "spring")
public interface EventoMapper {

    /** Converte RequestDTO → Entidade. */
    @Mapping(target = "categoria", ignore = true)
    @Mapping(target = "local", ignore = true)
    @Mapping(target = "organizador", ignore = true)
    @Mapping(target = "inscricoes", ignore = true)
    @Mapping(target = "bannerUrl", ignore = true)
    @Mapping(target = "eventosFavoritos", ignore = true)
    Evento requestDTOToEntity(EventoRequestDTO eventoRequestDTO);

    /** Converte Entidade → ResponseDTO completo. */
    @Mapping(source = "categoria.id", target = "categoriaId")
    @Mapping(source = "categoria.nome", target = "categoriaNome")
    @Mapping(source = "local.id", target = "localId")
    @Mapping(source = "local.nome", target = "localNome")
    @Mapping(source = "organizador.id", target = "organizadorId")
    @Mapping(source = "organizador.nome", target = "organizadorNome")
    @Mapping(source = "organizador.email", target = "organizadorEmail")
    EventoResponseDTO entityToResponseDTO(Evento evento);

    List<EventoResponseDTO> entityListToResponseDTOList(List<Evento> eventos);

    /** Converte Entidade → SummaryDTO. */
    @Mapping(source = "categoria.nome", target = "categoriaNome")
    @Mapping(source = "local.nome", target = "localNome")
    EventoSummaryDTO entityToSummaryDTO(Evento evento);

    List<EventoSummaryDTO> entityListToSummaryDTOList(List<Evento> eventos);

    /** Atualiza campos escalares de um Evento existente a partir de um DTO. */
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "categoria", ignore = true)
    @Mapping(target = "local", ignore = true)
    @Mapping(target = "organizador", ignore = true)
    @Mapping(target = "inscricoes", ignore = true)
    @Mapping(target = "bannerUrl", ignore = true)
    @Mapping(target = "eventosFavoritos", ignore = true)
    void updateEntityFromDTO(EventoRequestDTO dto, @MappingTarget Evento entity);
}
