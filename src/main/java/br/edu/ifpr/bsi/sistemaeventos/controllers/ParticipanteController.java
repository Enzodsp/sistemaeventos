package br.edu.ifpr.bsi.sistemaeventos.controllers;

import br.edu.ifpr.bsi.sistemaeventos.model.participante.Participante;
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
    public List<Participante> listar() {
        return participanteService.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Participante> buscarPorId(@PathVariable Long id) {
        return participanteService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Participante> criar(@RequestBody Participante participante) {
        Participante salvo = participanteService.criar(participante);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Participante> atualizar(@PathVariable Long id, @RequestBody Participante participanteAtualizado) {
        Participante atualizado = participanteService.atualizar(id, participanteAtualizado);
        return atualizado != null ? ResponseEntity.ok(atualizado) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        boolean deletado = participanteService.deletar(id);
        return deletado ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

    // Endpoints de busca adicionais
    @GetMapping("/buscar")
    public List<Participante> buscarPorNome(@RequestParam String nome) {
        return participanteService.buscarPorNome(nome);
    }

    @GetMapping("/cpf/{cpf}")
    public List<Participante> buscarPorCpf(@PathVariable String cpf) {
        return participanteService.buscarPorCpf(cpf);
    }

    @GetMapping("/email/{email}")
    public List<Participante> buscarPorEmail(@PathVariable String email) {
        return participanteService.buscarPorEmail(email);
    }

    @GetMapping("/contem")
    public List<Participante> buscarPorNomeContendo(@RequestParam String nome) {
        return participanteService.buscarPorNomeContendo(nome);
    }

    @GetMapping("/evento/{eventoId}")
    public List<Participante> buscarParticipantesPorEvento(@PathVariable Long eventoId) {
        return participanteService.buscarParticipantesPorEvento(eventoId);
    }
}