package br.edu.ifpr.bsi.sistemaeventos.mappers;

import br.edu.ifpr.bsi.sistemaeventos.model.categoria.Categoria;
import br.edu.ifpr.bsi.sistemaeventos.model.categoria.CategoriaRequestDTO;
import br.edu.ifpr.bsi.sistemaeventos.model.categoria.CategoriaResponseDTO;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CategoriaMapper {
    Categoria requestDTOToEntity(CategoriaRequestDTO categoriaRequestDTO);
    CategoriaResponseDTO entityToResponseDTO(Categoria categoria);
    List<CategoriaResponseDTO> entityListToResponseDTOList(List<Categoria> categorias);
}
