package br.edu.ifpr.bsi.sistemaeventos.mappers;

import br.edu.ifpr.bsi.sistemaeventos.model.local.Local;
import br.edu.ifpr.bsi.sistemaeventos.model.local.LocalRequestDTO;
import br.edu.ifpr.bsi.sistemaeventos.model.local.LocalResponseDTO;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring", uses = {EnderecoMapper.class})
public interface LocalMapper {
    Local requestDTOToEntity(LocalRequestDTO localRequestDTO);
    LocalResponseDTO entityToResponseDTO(Local local);
    List<LocalResponseDTO> entityListToResponseDTOList(List<Local> locais);
}
