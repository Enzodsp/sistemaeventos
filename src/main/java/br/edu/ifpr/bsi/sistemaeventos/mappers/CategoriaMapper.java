package br.edu.ifpr.bsi.sistemaeventos.mappers;

import br.edu.ifpr.bsi.sistemaeventos.model.categoria.Categoria;
import br.edu.ifpr.bsi.sistemaeventos.model.categoria.CategoriaRequestDTO;
import br.edu.ifpr.bsi.sistemaeventos.model.categoria.CategoriaResponseDTO;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CategoriaMapper {
    Categoria requestDTOToEntity(CategoriaRequestDTO categoriaRequestDTO);
    CategoriaResponseDTO entityToResponseDTO(Categoria categoria);
    List<CategoriaResponseDTO> entityListToResponseDTOList(List<Categoria> categorias);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityFromDTO(CategoriaRequestDTO dto, @MappingTarget Categoria entity);
}
