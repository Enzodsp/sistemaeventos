package br.edu.ifpr.bsi.sistemaeventos.mappers;

import br.edu.ifpr.bsi.sistemaeventos.model.local.Local;
import br.edu.ifpr.bsi.sistemaeventos.model.local.LocalRequestDTO;
import br.edu.ifpr.bsi.sistemaeventos.model.local.LocalResponseDTO;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

@Mapper(componentModel = "spring", uses = {EnderecoMapper.class})
public interface LocalMapper {
    Local requestDTOToEntity(LocalRequestDTO localRequestDTO);
    LocalResponseDTO entityToResponseDTO(Local local);
    List<LocalResponseDTO> entityListToResponseDTOList(List<Local> locais);

    /** Atualiza campos escalares de um Local existente a partir do DTO. */
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "endereco", ignore = true)
    void updateEntityFromDTO(LocalRequestDTO dto, @MappingTarget Local entity);
}
