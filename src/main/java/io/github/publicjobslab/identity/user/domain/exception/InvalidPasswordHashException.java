package io.github.publicjobslab.identity.user.domain.exception;

public final class InvalidPasswordHashException extends RuntimeException {

    public InvalidPasswordHashException() {
        super("Le hash du mot de passe est invalide.");
    }
}