package br.edu.ifpr.bsi.sistemaeventos.exceptions;

/** Lançada quando o usuário não está autenticado ou o token é inválido/expirado. */
public class  UnauthorizedException extends RuntimeException {
    public UnauthorizedException(String message) {
        super(message);
    }
}
