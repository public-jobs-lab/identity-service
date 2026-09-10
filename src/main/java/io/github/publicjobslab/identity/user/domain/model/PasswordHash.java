package io.github.publicjobslab.identity.user.domain.model;

import io.github.publicjobslab.identity.user.domain.exception.InvalidPasswordHashException;

import java.util.Objects;

public record PasswordHash(String value) {

    public PasswordHash {
        Objects.requireNonNull(value);

        if (value.isBlank()) {
            throw new InvalidPasswordHashException();
        }
    }
}