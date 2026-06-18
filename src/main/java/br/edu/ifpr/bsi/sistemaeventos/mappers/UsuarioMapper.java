package br.edu.ifpr.bsi.sistemaeventos.mappers;

import br.edu.ifpr.bsi.sistemaeventos.model.usuario.Usuario;
import br.edu.ifpr.bsi.sistemaeventos.model.usuario.UsuarioRequestDTO;
import br.edu.ifpr.bsi.sistemaeventos.model.usuario.UsuarioResponseDTO;
import br.edu.ifpr.bsi.sistemaeventos.model.usuario.UsuarioSummaryDTO;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UsuarioMapper {

    /** Converte RequestDTO → Entidade. */
    @Mapping(target = "eventosOrganizados", ignore = true)
    @Mapping(target = "eventosFavoritos", ignore = true)
    Usuario requestDTOToEntity(UsuarioRequestDTO usuarioRequestDTO);

    UsuarioResponseDTO entityToResponseDTO(Usuario usuario);

    List<UsuarioResponseDTO> entityListToResponseDTOList(List<Usuario> usuarios);

    /** Converte Entidade → SummaryDTO. */
    UsuarioSummaryDTO entityToSummaryDTO(Usuario usuario);

    List<UsuarioSummaryDTO> entityListToSummaryDTOList(List<Usuario> usuarios);

    /** Atualiza campos escalares de um Usuario existente a partir de um DTO. */
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "eventosOrganizados", ignore = true)
    @Mapping(target = "eventosFavoritos", ignore = true)
    @Mapping(target = "senha", ignore = true)
    void updateEntityFromDTO(UsuarioRequestDTO dto, @MappingTarget Usuario entity);
}
