package io.github.publicjobslab.identity.user.domain.exception;

public final class EmailAlreadyUsedException extends RuntimeException {

    public EmailAlreadyUsedException() {
        super("Cette adresse email est déjà utilisée.");
    }
}