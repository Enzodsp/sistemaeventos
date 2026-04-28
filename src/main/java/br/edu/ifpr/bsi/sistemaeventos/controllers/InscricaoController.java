package br.edu.ifpr.bsi.sistemaeventos.controllers;

import br.edu.ifpr.bsi.sistemaeventos.model.inscricao.InscricaoRequestDTO;
import br.edu.ifpr.bsi.sistemaeventos.model.inscricao.InscricaoResponseDTO;
import br.edu.ifpr.bsi.sistemaeventos.services.InscricaoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inscricoes")
public class InscricaoController {

    @Autowired
    private InscricaoService inscricaoService;

    @GetMapping
    public ResponseEntity<List<InscricaoResponseDTO>> listar() {
        return ResponseEntity.ok(inscricaoService.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<InscricaoResponseDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(inscricaoService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<InscricaoResponseDTO> criar(@RequestBody InscricaoRequestDTO inscricaoRequestDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(inscricaoService.criar(inscricaoRequestDTO));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<InscricaoResponseDTO> atualizarStatus(@PathVariable Long id, @RequestParam String status) {
        return ResponseEntity.ok(inscricaoService.atualizarStatus(id, status));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        inscricaoService.deletar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/evento/{eventoId}")
    public ResponseEntity<List<InscricaoResponseDTO>> buscarPorEvento(@PathVariable Long eventoId) {
        return ResponseEntity.ok(inscricaoService.buscarPorEvento(eventoId));
    }

    @GetMapping("/participante/{participanteId}")
    public ResponseEntity<List<InscricaoResponseDTO>> buscarPorParticipante(@PathVariable Long participanteId) {
        return ResponseEntity.ok(inscricaoService.buscarPorParticipante(participanteId));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<InscricaoResponseDTO>> buscarPorStatus(@PathVariable String status) {
        return ResponseEntity.ok(inscricaoService.buscarPorStatus(status));
    }

    @GetMapping("/verificar")
    public ResponseEntity<Boolean> verificarInscricao(@RequestParam Long eventoId, @RequestParam Long participanteId) {
        return ResponseEntity.ok(inscricaoService.isParticipanteInscrito(eventoId, participanteId));
    }
}
