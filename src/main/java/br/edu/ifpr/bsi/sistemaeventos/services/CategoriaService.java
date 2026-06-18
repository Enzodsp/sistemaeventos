package br.edu.ifpr.bsi.sistemaeventos.services;

import br.edu.ifpr.bsi.sistemaeventos.exceptions.NotFoundException;
import br.edu.ifpr.bsi.sistemaeventos.mappers.CategoriaMapper;
import br.edu.ifpr.bsi.sistemaeventos.model.categoria.Categoria;
import br.edu.ifpr.bsi.sistemaeventos.model.categoria.CategoriaRequestDTO;
import br.edu.ifpr.bsi.sistemaeventos.model.categoria.CategoriaResponseDTO;
import br.edu.ifpr.bsi.sistemaeventos.repositories.CategoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CategoriaService {

    @Autowired
    private CategoriaRepository categoriaRepository;

    @Autowired
    private CategoriaMapper categoriaMapper;

    public Page<CategoriaResponseDTO> listar(Pageable pageable) {
        return categoriaRepository.findAll(pageable).map(categoriaMapper::entityToResponseDTO);
    }

    public Categoria buscarEntidadePorId(Long id) {
        return categoriaRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Categoria não encontrada para o id " + id));
    }

    public CategoriaResponseDTO buscarPorId(Long id) {
        return categoriaMapper.entityToResponseDTO(buscarEntidadePorId(id));
    }

    @Transactional
    public CategoriaResponseDTO criar(CategoriaRequestDTO categoriaRequestDTO) {
        Categoria categoria = categoriaMapper.requestDTOToEntity(categoriaRequestDTO);
        return categoriaMapper.entityToResponseDTO(categoriaRepository.save(categoria));
    }

    @Transactional
    public CategoriaResponseDTO atualizar(Long id, CategoriaRequestDTO categoriaRequestDTO) {
        Categoria categoriaExistente = buscarEntidadePorId(id);
        categoriaMapper.updateEntityFromDTO(categoriaRequestDTO, categoriaExistente);
        return categoriaMapper.entityToResponseDTO(categoriaRepository.save(categoriaExistente));
    }

    @Transactional
    public void deletar(Long id) {
        buscarEntidadePorId(id);
        categoriaRepository.deleteById(id);
    }
}
