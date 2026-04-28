package br.edu.ifpr.bsi.sistemaeventos.services;

import br.edu.ifpr.bsi.sistemaeventos.exceptions.NotFoundException;
import br.edu.ifpr.bsi.sistemaeventos.mappers.CategoriaMapper;
import br.edu.ifpr.bsi.sistemaeventos.model.categoria.Categoria;
import br.edu.ifpr.bsi.sistemaeventos.model.categoria.CategoriaRequestDTO;
import br.edu.ifpr.bsi.sistemaeventos.model.categoria.CategoriaResponseDTO;
import br.edu.ifpr.bsi.sistemaeventos.repositories.CategoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaService {

    @Autowired
    private CategoriaRepository categoriaRepository;

    @Autowired
    private CategoriaMapper categoriaMapper;

    public List<CategoriaResponseDTO> listar() {
        return categoriaMapper.entityListToResponseDTOList(categoriaRepository.findAll());
    }

    public Categoria buscarEntidadePorId(Long id) {
        return categoriaRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Categoria não encontrada para o id " + id));
    }

    public CategoriaResponseDTO buscarPorId(Long id) {
        return categoriaMapper.entityToResponseDTO(buscarEntidadePorId(id));
    }

    public CategoriaResponseDTO criar(CategoriaRequestDTO categoriaRequestDTO) {
        Categoria categoria = categoriaMapper.requestDTOToEntity(categoriaRequestDTO);
        return categoriaMapper.entityToResponseDTO(categoriaRepository.save(categoria));
    }

    public CategoriaResponseDTO atualizar(Long id, CategoriaRequestDTO categoriaRequestDTO) {
        Categoria categoriaExistente = buscarEntidadePorId(id);
        Categoria categoriaAtualizada = categoriaMapper.requestDTOToEntity(categoriaRequestDTO);
        categoriaExistente.setNome(categoriaAtualizada.getNome());
        categoriaExistente.setDescricao(categoriaAtualizada.getDescricao());
        return categoriaMapper.entityToResponseDTO(categoriaRepository.save(categoriaExistente));
    }

    public void deletar(Long id) {
        buscarEntidadePorId(id);
        categoriaRepository.deleteById(id);
    }
}
