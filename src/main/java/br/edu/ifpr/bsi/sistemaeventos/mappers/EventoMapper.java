package br.edu.ifpr.bsi.sistemaeventos.mappers;

import br.edu.ifpr.bsi.sistemaeventos.model.evento.Evento;
import br.edu.ifpr.bsi.sistemaeventos.model.evento.EventoRequestDTO;
import br.edu.ifpr.bsi.sistemaeventos.model.evento.EventoResponseDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface EventoMapper {
    @Mapping(target = "categoria", ignore = true)
    @Mapping(target = "local", ignore = true)
    @Mapping(target = "organizador", ignore = true)
    @Mapping(target = "inscricoes", ignore = true)
    Evento requestDTOToEntity(EventoRequestDTO eventoRequestDTO);

    @Mapping(source = "categoria.id", target = "categoriaId")
    @Mapping(source = "categoria.nome", target = "categoriaNome")
    @Mapping(source = "local.id", target = "localId")
    @Mapping(source = "local.nome", target = "localNome")
    @Mapping(source = "organizador.id", target = "organizadorId")
    @Mapping(source = "organizador.nome", target = "organizadorNome")
    @Mapping(source = "organizador.email", target = "organizadorEmail")
    EventoResponseDTO entityToResponseDTO(Evento evento);

    List<EventoResponseDTO> entityListToResponseDTOList(List<Evento> eventos);
}
