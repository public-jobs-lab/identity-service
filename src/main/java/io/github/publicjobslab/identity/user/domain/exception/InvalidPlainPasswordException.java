package io.github.publicjobslab.identity.user.domain.exception;

public final class InvalidPlainPasswordException extends RuntimeException {

    public InvalidPlainPasswordException() {
        super("Le mot de passe ne respecte pas les règles de sécurité.");
    }
}