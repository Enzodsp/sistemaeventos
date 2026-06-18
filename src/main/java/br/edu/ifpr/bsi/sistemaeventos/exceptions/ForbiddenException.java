package br.edu.ifpr.bsi.sistemaeventos.exceptions;

/** Lançada quando o usuário autenticado não tem permissão para acessar o recurso. */
public class ForbiddenException extends RuntimeException {
    public ForbiddenException(String message) {
        super(message);
    }
}
