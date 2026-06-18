package br.edu.ifpr.bsi.sistemaeventos.mappers;

import br.edu.ifpr.bsi.sistemaeventos.model.inscricao.Inscricao;
import br.edu.ifpr.bsi.sistemaeventos.model.inscricao.InscricaoRequestDTO;
import br.edu.ifpr.bsi.sistemaeventos.model.inscricao.InscricaoResponseDTO;
import br.edu.ifpr.bsi.sistemaeventos.model.inscricao.InscricaoSummaryDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface InscricaoMapper {

    /** Converte Entidade → ResponseDTO completo. */
    @Mapping(source = "evento.id",      target = "eventoId")
    @Mapping(source = "evento.nome",    target = "eventoNome")
    @Mapping(source = "usuario.id",     target = "participanteId")
    @Mapping(source = "usuario.nome",   target = "participanteNome")
    @Mapping(source = "usuario.email",  target = "participanteEmail")
    InscricaoResponseDTO entityToResponseDTO(Inscricao inscricao);

    List<InscricaoResponseDTO> entityListToResponseDTOList(List<Inscricao> inscricoes);

    /** Converte RequestDTO → Entidade. */
    @Mapping(target = "evento",         ignore = true)
    @Mapping(target = "usuario",        ignore = true)
    @Mapping(target = "dataInscricao",  ignore = true)
    Inscricao requestDTOToEntity(InscricaoRequestDTO inscricaoRequestDTO);

    /** Converte Entidade → SummaryDTO. */
    @Mapping(source = "evento.id",      target = "eventoId")
    @Mapping(source = "evento.nome",    target = "eventoNome")
    @Mapping(source = "usuario.id",     target = "participanteId")
    @Mapping(source = "usuario.nome",   target = "participanteNome")
    InscricaoSummaryDTO entityToSummaryDTO(Inscricao inscricao);

    List<InscricaoSummaryDTO> entityListToSummaryDTOList(List<Inscricao> inscricoes);
}
