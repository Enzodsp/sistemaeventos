package br.edu.ifpr.bsi.sistemaeventos.controllers;

import br.edu.ifpr.bsi.sistemaeventos.model.auth.LoginRequestDTO;
import br.edu.ifpr.bsi.sistemaeventos.model.auth.LoginResponseDTO;
import br.edu.ifpr.bsi.sistemaeventos.model.auth.RegisterRequestDTO;
import br.edu.ifpr.bsi.sistemaeventos.services.AuthService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controller responsável pelos endpoints de autenticação.
 */
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    /**
     * Autentica o usuário com e-mail e senha.
     * Retorna um Access Token JWT no corpo e define o Refresh Token como cookie httpOnly.
     */
    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(
            @Valid @RequestBody LoginRequestDTO request,
            HttpServletResponse response) {
        return ResponseEntity.ok(authService.login(request, response));
    }

    /** Registra um novo usuário (PARTICIPANTE ou ORGANIZADOR) e autentica automaticamente. */
    @PostMapping("/register")
    public ResponseEntity<LoginResponseDTO> register(
            @Valid @RequestBody RegisterRequestDTO request,
            HttpServletResponse response) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(authService.register(request, response));
    }

    /** Renova o Access Token usando o Refresh Token do cookie httpOnly. */
    @PostMapping("/refresh")
    public ResponseEntity<LoginResponseDTO> refresh(
            HttpServletRequest request,
            HttpServletResponse response) {
        return ResponseEntity.ok(authService.refresh(request, response));
    }

    /** Realiza o logout revogando o Refresh Token e limpando o cookie. */
    @PostMapping("/logout")
    public ResponseEntity<Void> logout(
            HttpServletRequest request,
            HttpServletResponse response) {
        authService.logout(request, response);
        return ResponseEntity.noContent().build();
    }
}
