package br.edu.ifpr.bsi.sistemaeventos.controllers;

import br.edu.ifpr.bsi.sistemaeventos.model.participante.ParticipanteRequestDTO;
import br.edu.ifpr.bsi.sistemaeventos.model.participante.ParticipanteResponseDTO;
import br.edu.ifpr.bsi.sistemaeventos.services.ParticipanteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/participantes")
public class ParticipanteController {

    @Autowired
    private ParticipanteService participanteService;

    @GetMapping
    public ResponseEntity<List<ParticipanteResponseDTO>> listar() {
        return ResponseEntity.ok(participanteService.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ParticipanteResponseDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(participanteService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<ParticipanteResponseDTO> criar(@RequestBody ParticipanteRequestDTO participanteRequestDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(participanteService.criar(participanteRequestDTO));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ParticipanteResponseDTO> atualizar(@PathVariable Long id, @RequestBody ParticipanteRequestDTO participanteRequestDTO) {
        return ResponseEntity.ok(participanteService.atualizar(id, participanteRequestDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        participanteService.deletar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<ParticipanteResponseDTO>> buscarPorNome(@RequestParam String nome) {
        return ResponseEntity.ok(participanteService.buscarPorNome(nome));
    }

    @GetMapping("/cpf/{cpf}")
    public ResponseEntity<List<ParticipanteResponseDTO>> buscarPorCpf(@PathVariable String cpf) {
        return ResponseEntity.ok(participanteService.buscarPorCpf(cpf));
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<List<ParticipanteResponseDTO>> buscarPorEmail(@PathVariable String email) {
        return ResponseEntity.ok(participanteService.buscarPorEmail(email));
    }

    @GetMapping("/contem")
    public ResponseEntity<List<ParticipanteResponseDTO>> buscarPorNomeContendo(@RequestParam String nome) {
        return ResponseEntity.ok(participanteService.buscarPorNomeContendo(nome));
    }

    @GetMapping("/evento/{eventoId}")
    public ResponseEntity<List<ParticipanteResponseDTO>> buscarParticipantesPorEvento(@PathVariable Long eventoId) {
        return ResponseEntity.ok(participanteService.buscarParticipantesPorEvento(eventoId));
    }
}
