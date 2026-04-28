package br.edu.ifpr.bsi.sistemaeventos.mappers;

import br.edu.ifpr.bsi.sistemaeventos.model.participante.Participante;
import br.edu.ifpr.bsi.sistemaeventos.model.participante.ParticipanteRequestDTO;
import br.edu.ifpr.bsi.sistemaeventos.model.participante.ParticipanteResponseDTO;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ParticipanteMapper {
    Participante requestDTOToEntity(ParticipanteRequestDTO participanteRequestDTO);
    ParticipanteResponseDTO entityToResponseDTO(Participante participante);
    List<ParticipanteResponseDTO> entityListToResponseDTOList(List<Participante> participantes);
}
