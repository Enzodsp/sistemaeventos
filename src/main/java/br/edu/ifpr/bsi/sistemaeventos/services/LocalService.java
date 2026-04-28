package br.edu.ifpr.bsi.sistemaeventos.services;

import br.edu.ifpr.bsi.sistemaeventos.exceptions.BadRequestException;
import br.edu.ifpr.bsi.sistemaeventos.exceptions.NotFoundException;
import br.edu.ifpr.bsi.sistemaeventos.mappers.LocalMapper;
import br.edu.ifpr.bsi.sistemaeventos.model.local.Local;
import br.edu.ifpr.bsi.sistemaeventos.model.local.LocalRequestDTO;
import br.edu.ifpr.bsi.sistemaeventos.model.local.LocalResponseDTO;
import br.edu.ifpr.bsi.sistemaeventos.repositories.LocalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LocalService {

    @Autowired
    private LocalRepository localRepository;

    @Autowired
    private LocalMapper localMapper;

    public List<LocalResponseDTO> listar() {
        return localMapper.entityListToResponseDTOList(localRepository.findAll());
    }

    public Local buscarEntidadePorId(Long id) {
        return localRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Local não encontrado para o id " + id));
    }

    public LocalResponseDTO buscarPorId(Long id) {
        return localMapper.entityToResponseDTO(buscarEntidadePorId(id));
    }

    public LocalResponseDTO criar(LocalRequestDTO localRequestDTO) {
        Local local = localMapper.requestDTOToEntity(localRequestDTO);
        validarLocal(local);
        return localMapper.entityToResponseDTO(localRepository.save(local));
    }

    public LocalResponseDTO atualizar(Long id, LocalRequestDTO localRequestDTO) {
        Local localExistente = buscarEntidadePorId(id);
        Local localAtualizado = localMapper.requestDTOToEntity(localRequestDTO);
        validarLocal(localAtualizado);
        localExistente.setNome(localAtualizado.getNome());
        localExistente.setCapacidade(localAtualizado.getCapacidade());
        localExistente.setEndereco(localAtualizado.getEndereco());
        return localMapper.entityToResponseDTO(localRepository.save(localExistente));
    }

    public void deletar(Long id) {
        buscarEntidadePorId(id);
        localRepository.deleteById(id);
    }

    private void validarLocal(Local local) {
        if (local.getNome() == null || local.getNome().isBlank()) {
            throw new BadRequestException("O nome do local é obrigatório.");
        }
        if (local.getEndereco() == null) {
            throw new BadRequestException("O endereço do local é obrigatório.");
        }
        if (local.getEndereco().getCidade() == null || local.getEndereco().getCidade().isBlank()) {
            throw new BadRequestException("A cidade do endereço é obrigatória.");
        }
        if (local.getEndereco().getEstado() == null || local.getEndereco().getEstado().isBlank()) {
            throw new BadRequestException("O estado do endereço é obrigatório.");
        }
        if (local.getEndereco().getRua() == null || local.getEndereco().getRua().isBlank()) {
            throw new BadRequestException("A rua do endereço é obrigatória.");
        }
        if (local.getEndereco().getNumero() == null || local.getEndereco().getNumero().isBlank()) {
            throw new BadRequestException("O número do endereço é obrigatório.");
        }
        if (local.getEndereco().getCep() == null || local.getEndereco().getCep().isBlank()) {
            throw new BadRequestException("O CEP do endereço é obrigatório.");
        }
    }
}
