package br.edu.ifpr.bsi.sistemaeventos.services;

import br.edu.ifpr.bsi.sistemaeventos.exceptions.NotFoundException;
import br.edu.ifpr.bsi.sistemaeventos.mappers.ParticipanteMapper;
import br.edu.ifpr.bsi.sistemaeventos.model.participante.Participante;
import br.edu.ifpr.bsi.sistemaeventos.model.participante.ParticipanteRequestDTO;
import br.edu.ifpr.bsi.sistemaeventos.model.participante.ParticipanteResponseDTO;
import br.edu.ifpr.bsi.sistemaeventos.repositories.ParticipanteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ParticipanteService {

    @Autowired
    private ParticipanteRepository participanteRepository;

    @Autowired
    private ParticipanteMapper participanteMapper;

    public List<ParticipanteResponseDTO> listar() {
        return participanteMapper.entityListToResponseDTOList(participanteRepository.findAll());
    }

    public Participante buscarEntidadePorId(Long id) {
        return participanteRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Participante não encontrado para o id " + id));
    }

    public ParticipanteResponseDTO buscarPorId(Long id) {
        return participanteMapper.entityToResponseDTO(buscarEntidadePorId(id));
    }

    public ParticipanteResponseDTO criar(ParticipanteRequestDTO participanteRequestDTO) {
        Participante participante = participanteMapper.requestDTOToEntity(participanteRequestDTO);
        return participanteMapper.entityToResponseDTO(participanteRepository.save(participante));
    }

    public ParticipanteResponseDTO atualizar(Long id, ParticipanteRequestDTO participanteRequestDTO) {
        Participante participanteExistente = buscarEntidadePorId(id);
        Participante participanteAtualizado = participanteMapper.requestDTOToEntity(participanteRequestDTO);
        participanteExistente.setNome(participanteAtualizado.getNome());
        participanteExistente.setCpf(participanteAtualizado.getCpf());
        participanteExistente.setEmail(participanteAtualizado.getEmail());
        participanteExistente.setTelefone(participanteAtualizado.getTelefone());
        return participanteMapper.entityToResponseDTO(participanteRepository.save(participanteExistente));
    }

    public void deletar(Long id) {
        buscarEntidadePorId(id);
        participanteRepository.deleteById(id);
    }

    public List<ParticipanteResponseDTO> buscarPorNome(String nome) {
        return participanteMapper.entityListToResponseDTOList(participanteRepository.findByNome(nome));
    }

    public List<ParticipanteResponseDTO> buscarPorCpf(String cpf) {
        return participanteMapper.entityListToResponseDTOList(participanteRepository.findByCpf(cpf));
    }

    public List<ParticipanteResponseDTO> buscarPorEmail(String email) {
        return participanteMapper.entityListToResponseDTOList(participanteRepository.findByEmail(email));
    }

    public List<ParticipanteResponseDTO> buscarPorNomeContendo(String nome) {
        return participanteMapper.entityListToResponseDTOList(participanteRepository.getAllByNomeLike(nome));
    }

    public List<ParticipanteResponseDTO> buscarParticipantesPorEvento(Long eventoId) {
        return participanteMapper.entityListToResponseDTOList(participanteRepository.findParticipantesPorEvento(eventoId));
    }
}
