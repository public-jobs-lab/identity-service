package io.github.publicjobslab.identity.user.domain.model;

import io.github.publicjobslab.identity.user.domain.exception.InvalidPlainPasswordException;

import java.util.Objects;
import java.util.regex.Pattern;

public record PlainPassword(String value) {

    private static final int MIN_LENGTH = 12;

    private static final Pattern PASSWORD_PATTERN = Pattern.compile(
        "^(?=.*[A-Z])" +                 // Au moins une majuscule
        "(?=.*\\d)" +                   // Au moins un chiffre
        "(?=.*[^A-Za-z0-9])" +          // Au moins un caractère spécial
        ".{" + MIN_LENGTH + ",}$"       // Longueur minimale
    );

    public PlainPassword {
        Objects.requireNonNull(value);

        if (value.isBlank()) {
            throw new InvalidPlainPasswordException();
        }

        if (!PASSWORD_PATTERN.matcher(value).matches()) {
            throw new InvalidPlainPasswordException();
        }
    }
}