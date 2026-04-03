package br.edu.ifpr.bsi.sistemaeventos.controllers;

import br.edu.ifpr.bsi.sistemaeventos.model.inscricao.Inscricao;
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
    public List<Inscricao> listar() {
        return inscricaoService.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Inscricao> buscarPorId(@PathVariable Long id) {
        return inscricaoService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> criar(@RequestBody Inscricao inscricao) {
        try {
            Inscricao salva = inscricaoService.criar(inscricao);
            return ResponseEntity.status(HttpStatus.CREATED).body(salva);
        } catch (IllegalArgumentException | IllegalStateException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Inscricao> atualizarStatus(@PathVariable Long id, @RequestParam String status) {
        Inscricao atualizada = inscricaoService.atualizarStatus(id, status);
        return atualizada != null ? ResponseEntity.ok(atualizada) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        boolean deletado = inscricaoService.deletar(id);
        return deletado ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

    @GetMapping("/evento/{eventoId}")
    public List<Inscricao> buscarPorEvento(@PathVariable Long eventoId) {
        return inscricaoService.buscarPorEvento(eventoId);
    }

    @GetMapping("/participante/{participanteId}")
    public List<Inscricao> buscarPorParticipante(@PathVariable Long participanteId) {
        return inscricaoService.buscarPorParticipante(participanteId);
    }

    @GetMapping("/status/{status}")
    public List<Inscricao> buscarPorStatus(@PathVariable String status) {
        return inscricaoService.buscarPorStatus(status);
    }

    @GetMapping("/verificar")
    public ResponseEntity<Boolean> verificarInscricao(@RequestParam Long eventoId, @RequestParam Long participanteId) {
        boolean inscrito = inscricaoService.isParticipanteInscrito(eventoId, participanteId);
        return ResponseEntity.ok(inscrito);
    }
}