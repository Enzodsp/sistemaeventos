package br.edu.ifpr.bsi.sistemaeventos.controllers;

import br.edu.ifpr.bsi.sistemaeventos.model.evento.Evento;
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
    public List<Evento> listar() {
        return eventoService.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Evento> buscarPorId(@PathVariable Long id) {
        return eventoService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> criar(@RequestBody Evento evento) {
        try {
            Evento salvo = eventoService.criar(evento);
            return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> atualizar(@PathVariable Long id, @RequestBody Evento eventoAtualizado) {
        try {
            Evento atualizado = eventoService.atualizar(id, eventoAtualizado);
            if (atualizado == null) {
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.ok(atualizado);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        boolean deletado = eventoService.deletar(id);
        return deletado ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

    // Endpoints de busca
    @GetMapping("/buscar")
    public List<Evento> buscarPorNome(@RequestParam String nome) {
        return eventoService.buscarPorNome(nome);
    }

    @GetMapping("/categoria/{categoriaId}")
    public List<Evento> buscarPorCategoria(@PathVariable Long categoriaId) {
        return eventoService.buscarPorCategoria(categoriaId);
    }

    @GetMapping("/local/{localId}")
    public List<Evento> buscarPorLocal(@PathVariable Long localId) {
        return eventoService.buscarPorLocal(localId);
    }

    @GetMapping("/apos-data")
    public List<Evento> buscarAposData(@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime data) {
        return eventoService.buscarEventosAposData(data);
    }

    @GetMapping("/contem")
    public List<Evento> buscarPorNomeContendo(@RequestParam String nome) {
        return eventoService.buscarPorNomeContendo(nome);
    }

    @GetMapping("/capacidade")
    public List<Evento> buscarPorCapacidadeMin(@RequestParam Integer capacidade, @RequestParam(defaultValue = "10") int limit) {
        return eventoService.buscarPorCapacidadeMinima(capacidade, limit);
    }
}