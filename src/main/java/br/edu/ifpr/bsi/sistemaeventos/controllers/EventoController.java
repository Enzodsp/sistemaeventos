package br.edu.ifpr.bsi.sistemaeventos.controllers;

import br.edu.ifpr.bsi.sistemaeventos.model.evento.EventoRequestDTO;
import br.edu.ifpr.bsi.sistemaeventos.model.evento.EventoResponseDTO;
import br.edu.ifpr.bsi.sistemaeventos.services.EventoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/eventos")
public class EventoController {

    @Autowired
    private EventoService eventoService;

    @GetMapping
    public ResponseEntity<List<EventoResponseDTO>> listarOuBuscar(
            @RequestParam(required = false) Long id,
            @RequestParam(required = false) String nome,
            @RequestParam(required = false) Long categoriaId,
            @RequestParam(required = false) Long localId,
            @RequestParam(required = false) Long organizadorId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dataMin,
            @RequestParam(required = false) Integer capacidadeMin,
            @RequestParam(required = false) Integer limit
    ) {
        return ResponseEntity.ok(eventoService.buscar(id, nome, categoriaId, localId, organizadorId, dataMin, capacidadeMin, limit));
    }

    @GetMapping("/{id}")
    public ResponseEntity<EventoResponseDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(eventoService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<EventoResponseDTO> criar(@RequestBody EventoRequestDTO eventoRequestDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(eventoService.criar(eventoRequestDTO));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EventoResponseDTO> atualizar(@PathVariable Long id, @RequestBody EventoRequestDTO eventoRequestDTO) {
        return ResponseEntity.ok(eventoService.atualizar(id, eventoRequestDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        eventoService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
