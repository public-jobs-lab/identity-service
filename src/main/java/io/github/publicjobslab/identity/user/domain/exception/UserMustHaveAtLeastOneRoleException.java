package io.github.publicjobslab.identity.user.domain.exception;

public final class UserMustHaveAtLeastOneRoleException extends RuntimeException {

    public UserMustHaveAtLeastOneRoleException() {
        super("Un utilisateur doit posséder au moins un rôle.");
    }
}
