package br.edu.ifpr.bsi.sistemaeventos.mappers;

import br.edu.ifpr.bsi.sistemaeventos.model.endereco.Endereco;
import br.edu.ifpr.bsi.sistemaeventos.model.endereco.EnderecoRequestDTO;
import br.edu.ifpr.bsi.sistemaeventos.model.endereco.EnderecoResponseDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface EnderecoMapper {
    Endereco requestDTOToEntity(EnderecoRequestDTO enderecoRequestDTO);
    EnderecoResponseDTO entityToResponseDTO(Endereco endereco);
}
