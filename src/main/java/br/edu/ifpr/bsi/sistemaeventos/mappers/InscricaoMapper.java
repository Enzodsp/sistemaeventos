package br.edu.ifpr.bsi.sistemaeventos.mappers;

import br.edu.ifpr.bsi.sistemaeventos.model.inscricao.Inscricao;
import br.edu.ifpr.bsi.sistemaeventos.model.inscricao.InscricaoRequestDTO;
import br.edu.ifpr.bsi.sistemaeventos.model.inscricao.InscricaoResponseDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface InscricaoMapper {
    @Mapping(target = "evento", ignore = true)
    @Mapping(target = "participante", ignore = true)
    Inscricao requestDTOToEntity(InscricaoRequestDTO inscricaoRequestDTO);

    @Mapping(source = "evento.id", target = "eventoId")
    @Mapping(source = "evento.nome", target = "eventoNome")
    @Mapping(source = "participante.id", target = "participanteId")
    @Mapping(source = "participante.nome", target = "participanteNome")
    @Mapping(source = "participante.email", target = "participanteEmail")
    InscricaoResponseDTO entityToResponseDTO(Inscricao inscricao);

    List<InscricaoResponseDTO> entityListToResponseDTOList(List<Inscricao> inscricoes);
}
