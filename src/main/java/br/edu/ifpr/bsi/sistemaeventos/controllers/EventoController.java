package br.edu.ifpr.bsi.sistemaeventos.controllers;

import br.edu.ifpr.bsi.sistemaeventos.model.evento.EventoRequestDTO;
import br.edu.ifpr.bsi.sistemaeventos.model.evento.EventoResponseDTO;
import br.edu.ifpr.bsi.sistemaeventos.model.evento.StatusEvento;
import br.edu.ifpr.bsi.sistemaeventos.services.EventoService;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/eventos")
public class EventoController {

    @Autowired
    private EventoService eventoService;

    // ===== Leitura (pública) =====

    @GetMapping
    public ResponseEntity<Page<EventoResponseDTO>> listarOuBuscar(
            @RequestParam(required = false) Long id,
            @RequestParam(required = false) String nome,
            @RequestParam(required = false) Long categoriaId,
            @RequestParam(required = false) Long localId,
            @RequestParam(required = false) Long organizadorId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dataMin,
            @RequestParam(required = false) Integer capacidadeMin,
            Pageable pageable
    ) {
        if (id == null && nome == null && categoriaId == null && localId == null
                && organizadorId == null && dataMin == null && capacidadeMin == null) {
            return ResponseEntity.ok(eventoService.listar(pageable));
        }
        return ResponseEntity.ok(eventoService.buscar(id, nome, categoriaId, localId,
                organizadorId, dataMin, capacidadeMin, pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<EventoResponseDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(eventoService.buscarPorId(id));
    }

    // ===== Escrita (requer role ORGANIZADOR) =====

    @PostMapping
    @PreAuthorize("hasRole('ORGANIZADOR')")
    public ResponseEntity<EventoResponseDTO> criar(
            @Valid @RequestBody EventoRequestDTO eventoRequestDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(eventoService.criar(eventoRequestDTO));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ORGANIZADOR')")
    public ResponseEntity<EventoResponseDTO> atualizar(
            @PathVariable Long id,
            @Valid @RequestBody EventoRequestDTO eventoRequestDTO) {
        return ResponseEntity.ok(eventoService.atualizar(id, eventoRequestDTO));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ORGANIZADOR')")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        eventoService.deletar(id);
        return ResponseEntity.noContent().build();
    }

    // ===== Upload de Banner =====

    @PutMapping(value = "/{id}/banner", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @PreAuthorize("hasRole('ORGANIZADOR')")
    public ResponseEntity<EventoResponseDTO> uploadBanner(
            @PathVariable Long id,
            @RequestPart("banner") MultipartFile banner) {
        return ResponseEntity.ok(eventoService.uploadBanner(id, banner));
    }

    // ===== Mudança de Status =====

    @PatchMapping("/{id}/status")
    @PreAuthorize("hasRole('ORGANIZADOR')")
    public ResponseEntity<EventoResponseDTO> atualizarStatus(
            @PathVariable Long id,
            @RequestParam StatusEvento status) {
        return ResponseEntity.ok(eventoService.atualizarStatus(id, status));
    }
}
