package br.edu.ifpr.bsi.sistemaeventos.services;

import br.edu.ifpr.bsi.sistemaeventos.exceptions.NotFoundException;
import br.edu.ifpr.bsi.sistemaeventos.mappers.UsuarioMapper;
import br.edu.ifpr.bsi.sistemaeventos.model.usuario.Role;
import br.edu.ifpr.bsi.sistemaeventos.model.usuario.Usuario;
import br.edu.ifpr.bsi.sistemaeventos.model.usuario.UsuarioRequestDTO;
import br.edu.ifpr.bsi.sistemaeventos.model.usuario.UsuarioResponseDTO;
import br.edu.ifpr.bsi.sistemaeventos.repositories.UsuarioRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
public class UsuarioService {

    private static final Logger log = LoggerFactory.getLogger(UsuarioService.class);

    private static final String CLOUDINARY_PASTA_USUARIOS = "usuarios";

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private UsuarioMapper usuarioMapper;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private StorageService storageService;

    // ===== Leitura =====

    public Page<UsuarioResponseDTO> listar(Pageable pageable) {
        return usuarioRepository.findAll(pageable).map(usuarioMapper::entityToResponseDTO);
    }

    public Usuario buscarEntidadePorId(Long id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Usuário não encontrado para o id " + id));
    }

    public UsuarioResponseDTO buscarPorId(Long id) {
        return usuarioMapper.entityToResponseDTO(buscarEntidadePorId(id));
    }

    /** Retorna o perfil completo do usuário pelo e-mail */
    public UsuarioResponseDTO buscarMeuPerfil(String email) {
        Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new NotFoundException("Usuário não encontrado para o e-mail: " + email));
        return usuarioMapper.entityToResponseDTO(usuario);
    }

    // ===== Escrita =====

    /** Cria um novo usuário aplicando BCrypt na senha. */
    @Transactional
    public UsuarioResponseDTO criar(UsuarioRequestDTO usuarioRequestDTO) {
        Usuario usuario = usuarioMapper.requestDTOToEntity(usuarioRequestDTO);
        usuario.setSenha(passwordEncoder.encode(usuario.getSenha()));
        if (usuario.getRole() == null) {
            usuario.setRole(Role.PARTICIPANTE);
        }
        usuario.setAtivo(true);

        return usuarioMapper.entityToResponseDTO(usuarioRepository.save(usuario));
    }

    /** Atualiza dados do usuário. */
    @Transactional
    public UsuarioResponseDTO atualizar(Long id, UsuarioRequestDTO usuarioRequestDTO) {
        Usuario usuarioExistente = buscarEntidadePorId(id);
        usuarioMapper.updateEntityFromDTO(usuarioRequestDTO, usuarioExistente);
        if (usuarioRequestDTO.senha() != null && !usuarioRequestDTO.senha().isBlank()) {
            usuarioExistente.setSenha(passwordEncoder.encode(usuarioRequestDTO.senha()));
        }
        if (usuarioRequestDTO.role() != null) {
            usuarioExistente.setRole(usuarioRequestDTO.role());
        }

        return usuarioMapper.entityToResponseDTO(usuarioRepository.save(usuarioExistente));
    }

    @Transactional
    public void deletar(Long id) {
        buscarEntidadePorId(id);
        usuarioRepository.deleteById(id);
    }

    // ===== Upload de Foto de Perfil =====

    /**  Faz upload ou substituição da foto de perfil do usuário no Cloudinary. */
    @Transactional
    public UsuarioResponseDTO uploadFotoPerfil(Long id, MultipartFile foto) {
        storageService.validarArquivoDeImagem(foto);
        Usuario usuario = buscarEntidadePorId(id);
        String publicId = "usuario_" + id;
        String fotoUrl = storageService.upload(CLOUDINARY_PASTA_USUARIOS, foto, publicId);
        usuario.setFotoPerfil(fotoUrl);
        log.info("Foto de perfil do usuário {} atualizada: {}", id, fotoUrl);
        return usuarioMapper.entityToResponseDTO(usuarioRepository.save(usuario));
    }

    // ===== Busca =====

    public List<UsuarioResponseDTO> buscar(String nome, String email) {
        if (nome != null && !nome.isBlank()) {
            return usuarioMapper.entityListToResponseDTOList(
                    usuarioRepository.findByNomeContainingIgnoreCase(nome));
        }
        if (email != null && !email.isBlank()) {
            return usuarioMapper.entityListToResponseDTOList(
                    usuarioRepository.findByEmailContainingIgnoreCase(email));
        }
        return usuarioMapper.entityListToResponseDTOList(usuarioRepository.findAll());
    }
}
