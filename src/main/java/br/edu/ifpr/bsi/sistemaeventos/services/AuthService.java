package br.edu.ifpr.bsi.sistemaeventos.services;

import br.edu.ifpr.bsi.sistemaeventos.model.auth.LoginRequestDTO;
import br.edu.ifpr.bsi.sistemaeventos.model.auth.LoginResponseDTO;
import br.edu.ifpr.bsi.sistemaeventos.model.auth.RefreshToken;
import br.edu.ifpr.bsi.sistemaeventos.model.auth.RegisterRequestDTO;
import br.edu.ifpr.bsi.sistemaeventos.model.usuario.Role;
import br.edu.ifpr.bsi.sistemaeventos.model.usuario.Usuario;
import br.edu.ifpr.bsi.sistemaeventos.repositories.UsuarioRepository;
import br.edu.ifpr.bsi.sistemaeventos.security.JwtService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseCookie;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.Duration;

/**
 * Serviço de autenticação responsável por:
 *   Login — autentica credenciais, gera JWT e Refresh Token.
 *   Register — cria novo usuário, gera tokens automaticamente.
 *   Refresh — valida o cookie de Refresh Token, rotaciona e gera novo Access Token.
 *   Logout — revoga o Refresh Token e limpa o cookie.
 */
@Service
public class AuthService {

    private static final String REFRESH_TOKEN_COOKIE = "refreshToken";

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtService jwtService;

    @Autowired
    private RefreshTokenService refreshTokenService;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Value("${jwt.refresh-expiration:604800000}")
    private Long refreshExpiration;

    @Value("${app.cookie-secure:false}")
    private boolean cookieSecure;

    // ===== Operações de autenticação =====

    /** Autentica o usuário com e-mail e senha. */
    @Transactional
    public LoginResponseDTO login(LoginRequestDTO request, HttpServletResponse response) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.email(), request.senha())
        );

        Usuario usuario = usuarioRepository.findByEmail(request.email())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Usuário não encontrado."));

        String accessToken = jwtService.generateToken(usuario);
        RefreshToken refreshToken = refreshTokenService.criarRefreshToken(usuario);
        setRefreshTokenCookie(response, refreshToken.getToken());

        return buildResponse(accessToken, usuario);
    }

    /** Registra um novo usuário (PARTICIPANTE ou ORGANIZADOR) e autentica automaticamente.  */
    @Transactional
    public LoginResponseDTO register(RegisterRequestDTO request, HttpServletResponse response) {
        if (usuarioRepository.existsByEmail(request.email())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "E-mail já cadastrado. Use outro e-mail ou faça login.");
        }
        if (request.cpf() != null && !request.cpf().isBlank()
                && usuarioRepository.existsByCpf(request.cpf())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "CPF já cadastrado.");
        }

        // Criação do usuário
        Usuario usuario = new Usuario();
        usuario.setNome(request.nome());
        usuario.setEmail(request.email());
        usuario.setSenha(passwordEncoder.encode(request.senha())); // BCrypt
        usuario.setTelefone(request.telefone());
        usuario.setCpf(request.cpf());
        usuario.setRole(request.role() != null ? request.role() : Role.PARTICIPANTE);
        usuario.setAtivo(true);

        Usuario salvo = usuarioRepository.save(usuario);

        String accessToken = jwtService.generateToken(salvo);
        RefreshToken refreshToken = refreshTokenService.criarRefreshToken(salvo);
        setRefreshTokenCookie(response, refreshToken.getToken());

        return buildResponse(accessToken, salvo);
    }

    /** Renova o Access Token usando o Refresh Token do cookie httpOnly. */
    @Transactional
    public LoginResponseDTO refresh(HttpServletRequest request, HttpServletResponse response) {
        String tokenValue = extrairRefreshTokenDoCookie(request);
        if (tokenValue == null) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED, "Refresh token não encontrado. Faça login novamente.");
        }

        RefreshToken refreshToken = refreshTokenService.validarRefreshToken(tokenValue);
        RefreshToken novoRefreshToken = refreshTokenService.rotacionarRefreshToken(refreshToken);

        String novoAccessToken = jwtService.generateToken(refreshToken.getUsuario());
        setRefreshTokenCookie(response, novoRefreshToken.getToken());

        return buildResponse(novoAccessToken, refreshToken.getUsuario());
    }

    /** Realiza o logout: revoga o Refresh Token e limpa o cookie. */
    @Transactional
    public void logout(HttpServletRequest request, HttpServletResponse response) {
        String tokenValue = extrairRefreshTokenDoCookie(request);
        if (tokenValue != null) {
            refreshTokenService.revogarRefreshToken(tokenValue);
        }
        clearRefreshTokenCookie(response);
    }

    // ===== Métodos auxiliares =====

    /** Constrói o DTO de resposta de autenticação. */
    private LoginResponseDTO buildResponse(String accessToken, Usuario usuario) {
        return new LoginResponseDTO(
                accessToken,
                usuario.getId(),
                usuario.getNome(),
                usuario.getEmail(),
                usuario.getRole(),
                usuario.getFotoPerfil()
        );
    }

    /** Define o cookie httpOnly do Refresh Token na resposta. */
    private void setRefreshTokenCookie(HttpServletResponse response, String tokenValue) {
        ResponseCookie cookie = ResponseCookie.from(REFRESH_TOKEN_COOKIE, tokenValue)
                .httpOnly(true)
                .secure(cookieSecure)
                .path("/api/auth")
                .maxAge(Duration.ofMillis(refreshExpiration))
                .sameSite("Strict")
                .build();
        response.addHeader(HttpHeaders.SET_COOKIE, cookie.toString());
    }

    /** Limpa o cookie do Refresh Token definindo maxAge=0. */
    private void clearRefreshTokenCookie(HttpServletResponse response) {
        ResponseCookie cookie = ResponseCookie.from(REFRESH_TOKEN_COOKIE, "")
                .httpOnly(true)
                .secure(cookieSecure)
                .path("/api/auth")
                .maxAge(0)
                .sameSite("Strict")
                .build();
        response.addHeader(HttpHeaders.SET_COOKIE, cookie.toString());
    }

    /** Extrai o valor do Refresh Token dos cookies da requisição. */
    private String extrairRefreshTokenDoCookie(HttpServletRequest request) {
        if (request.getCookies() == null) return null;
        for (Cookie cookie : request.getCookies()) {
            if (REFRESH_TOKEN_COOKIE.equals(cookie.getName())) {
                return cookie.getValue();
            }
        }
        return null;
    }
}
