package br.edu.ifpr.bsi.sistemaeventos.services;

import br.edu.ifpr.bsi.sistemaeventos.exceptions.NotFoundException;
import br.edu.ifpr.bsi.sistemaeventos.mappers.LocalMapper;
import br.edu.ifpr.bsi.sistemaeventos.model.endereco.Endereco;
import br.edu.ifpr.bsi.sistemaeventos.model.local.Local;
import br.edu.ifpr.bsi.sistemaeventos.model.local.LocalRequestDTO;
import br.edu.ifpr.bsi.sistemaeventos.model.local.LocalResponseDTO;
import br.edu.ifpr.bsi.sistemaeventos.repositories.LocalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class LocalService {

    @Autowired
    private LocalRepository localRepository;

    @Autowired
    private LocalMapper localMapper;

    public Page<LocalResponseDTO> listar(Pageable pageable) {
        return localRepository.findAll(pageable).map(localMapper::entityToResponseDTO);
    }

    public Local buscarEntidadePorId(Long id) {
        return localRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Local não encontrado para o id " + id));
    }

    public LocalResponseDTO buscarPorId(Long id) {
        return localMapper.entityToResponseDTO(buscarEntidadePorId(id));
    }

    @Transactional
    public LocalResponseDTO criar(LocalRequestDTO localRequestDTO) {
        Local local = localMapper.requestDTOToEntity(localRequestDTO);
        return localMapper.entityToResponseDTO(localRepository.save(local));
    }

    @Transactional
    public LocalResponseDTO atualizar(Long id, LocalRequestDTO localRequestDTO) {
        Local localExistente = buscarEntidadePorId(id);
        localMapper.updateEntityFromDTO(localRequestDTO, localExistente);
        if (localRequestDTO.endereco() != null) {
            Endereco end = localExistente.getEndereco();
            if (end == null) {
                end = new Endereco();
                localExistente.setEndereco(end);
            }
            end.setRua(localRequestDTO.endereco().rua());
            end.setNumero(localRequestDTO.endereco().numero());
            end.setComplemento(localRequestDTO.endereco().complemento());
            end.setBairro(localRequestDTO.endereco().bairro());
            end.setCidade(localRequestDTO.endereco().cidade());
            end.setEstado(localRequestDTO.endereco().estado());
            end.setCep(localRequestDTO.endereco().cep());
            end.setPais(localRequestDTO.endereco().pais());
        }
        return localMapper.entityToResponseDTO(localRepository.save(localExistente));
    }

    @Transactional
    public void deletar(Long id) {
        buscarEntidadePorId(id);
        localRepository.deleteById(id);
    }
}
