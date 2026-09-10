package io.github.publicjobslab.identity.user.domain.exception;

public final class InvalidEmailException extends RuntimeException {

    public InvalidEmailException() {
        super("L'adresse email est invalide.");
    }
}