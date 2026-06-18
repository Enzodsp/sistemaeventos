package br.edu.ifpr.bsi.sistemaeventos.controllers;

import br.edu.ifpr.bsi.sistemaeventos.model.inscricao.InscricaoRequestDTO;
import br.edu.ifpr.bsi.sistemaeventos.model.inscricao.InscricaoResponseDTO;
import br.edu.ifpr.bsi.sistemaeventos.model.inscricao.StatusInscricao;
import br.edu.ifpr.bsi.sistemaeventos.services.InscricaoService;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/inscricoes")
public class InscricaoController {

    @Autowired
    private InscricaoService inscricaoService;

    @GetMapping
    public ResponseEntity<Page<InscricaoResponseDTO>> listar(Pageable pageable) {
        return ResponseEntity.ok(inscricaoService.listar(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<InscricaoResponseDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(inscricaoService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<InscricaoResponseDTO> criar(
            @Valid @RequestBody InscricaoRequestDTO inscricaoRequestDTO) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(inscricaoService.criar(inscricaoRequestDTO));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<InscricaoResponseDTO> atualizarStatus(
            @PathVariable Long id,
            @RequestParam StatusInscricao status) {
        return ResponseEntity.ok(inscricaoService.atualizarStatus(id, status));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        inscricaoService.deletar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/evento/{eventoId}")
    public ResponseEntity<Page<InscricaoResponseDTO>> buscarPorEvento(
            @PathVariable Long eventoId,
            Pageable pageable) {
        return ResponseEntity.ok(inscricaoService.buscarPorEvento(eventoId, pageable));
    }

    @GetMapping("/participante/{participanteId}")
    public ResponseEntity<Page<InscricaoResponseDTO>> buscarPorParticipante(
            @PathVariable Long participanteId,
            Pageable pageable) {
        return ResponseEntity.ok(inscricaoService.buscarPorParticipante(participanteId, pageable));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<Page<InscricaoResponseDTO>> buscarPorStatus(
            @PathVariable StatusInscricao status,
            Pageable pageable) {
        return ResponseEntity.ok(inscricaoService.buscarPorStatus(status, pageable));
    }

    @GetMapping("/verificar")
    public ResponseEntity<Boolean> verificarInscricao(
            @RequestParam Long eventoId,
            @RequestParam Long participanteId) {
        return ResponseEntity.ok(inscricaoService.isParticipanteInscrito(eventoId, participanteId));
    }
}
