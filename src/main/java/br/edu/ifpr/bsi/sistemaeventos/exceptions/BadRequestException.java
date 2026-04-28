package br.edu.ifpr.bsi.sistemaeventos.exceptions;

public class BadRequestException extends RuntimeException {
    public BadRequestException(String message) {
        super(message);
    }
}
