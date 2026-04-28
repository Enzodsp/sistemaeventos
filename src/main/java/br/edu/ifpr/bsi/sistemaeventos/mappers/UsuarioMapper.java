package br.edu.ifpr.bsi.sistemaeventos.mappers;

import br.edu.ifpr.bsi.sistemaeventos.model.usuario.Usuario;
import br.edu.ifpr.bsi.sistemaeventos.model.usuario.UsuarioRequestDTO;
import br.edu.ifpr.bsi.sistemaeventos.model.usuario.UsuarioResponseDTO;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UsuarioMapper {
    Usuario requestDTOToEntity(UsuarioRequestDTO usuarioRequestDTO);
    UsuarioResponseDTO entityToResponseDTO(Usuario usuario);
    List<UsuarioResponseDTO> entityListToResponseDTOList(List<Usuario> usuarios);
}
