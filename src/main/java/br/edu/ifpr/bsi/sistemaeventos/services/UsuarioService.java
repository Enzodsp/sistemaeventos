package br.edu.ifpr.bsi.sistemaeventos.services;

import br.edu.ifpr.bsi.sistemaeventos.exceptions.NotFoundException;
import br.edu.ifpr.bsi.sistemaeventos.mappers.UsuarioMapper;
import br.edu.ifpr.bsi.sistemaeventos.model.usuario.Usuario;
import br.edu.ifpr.bsi.sistemaeventos.model.usuario.UsuarioRequestDTO;
import br.edu.ifpr.bsi.sistemaeventos.model.usuario.UsuarioResponseDTO;
import br.edu.ifpr.bsi.sistemaeventos.repositories.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private UsuarioMapper usuarioMapper;

    public List<UsuarioResponseDTO> listar() {
        return usuarioMapper.entityListToResponseDTOList(usuarioRepository.findAll());
    }

    public Usuario buscarEntidadePorId(Long id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Usuário não encontrado para o id " + id));
    }

    public UsuarioResponseDTO buscarPorId(Long id) {
        return usuarioMapper.entityToResponseDTO(buscarEntidadePorId(id));
    }

    public UsuarioResponseDTO criar(UsuarioRequestDTO usuarioRequestDTO) {
        Usuario usuario = usuarioMapper.requestDTOToEntity(usuarioRequestDTO);
        return usuarioMapper.entityToResponseDTO(usuarioRepository.save(usuario));
    }

    public UsuarioResponseDTO atualizar(Long id, UsuarioRequestDTO usuarioRequestDTO) {
        Usuario usuarioExistente = buscarEntidadePorId(id);
        Usuario usuarioAtualizado = usuarioMapper.requestDTOToEntity(usuarioRequestDTO);
        usuarioExistente.setNome(usuarioAtualizado.getNome());
        usuarioExistente.setEmail(usuarioAtualizado.getEmail());
        usuarioExistente.setSenha(usuarioAtualizado.getSenha());
        usuarioExistente.setTelefone(usuarioAtualizado.getTelefone());
        usuarioExistente.setCpf(usuarioAtualizado.getCpf());
        return usuarioMapper.entityToResponseDTO(usuarioRepository.save(usuarioExistente));
    }

    public void deletar(Long id) {
        buscarEntidadePorId(id);
        usuarioRepository.deleteById(id);
    }

    public List<UsuarioResponseDTO> buscar(String nome, String email) {
        if (nome != null && !nome.isBlank()) {
            return usuarioMapper.entityListToResponseDTOList(usuarioRepository.findByNomeContainingIgnoreCase(nome));
        }
        if (email != null && !email.isBlank()) {
            return usuarioMapper.entityListToResponseDTOList(usuarioRepository.findByEmailContainingIgnoreCase(email));
        }
        return listar();
    }
}
