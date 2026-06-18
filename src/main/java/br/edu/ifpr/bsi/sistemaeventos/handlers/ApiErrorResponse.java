package br.edu.ifpr.bsi.sistemaeventos.handlers;

import java.time.LocalDateTime;
import java.util.Map;

/**
 * DTO de resposta padronizado para erros da API.
 */
public record ApiErrorResponse(
        LocalDateTime timestamp,
        int status,
        String error,
        String message,
        String path,
        Map<String, String> errors
) {}
