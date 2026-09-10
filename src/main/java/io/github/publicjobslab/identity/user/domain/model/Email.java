package io.github.publicjobslab.identity.user.domain.model;

import io.github.publicjobslab.identity.user.domain.exception.InvalidEmailException;

import java.util.Locale;
import java.util.Objects;
import java.util.regex.Pattern;

public record Email(String value) {

    private static final Pattern EMAIL_PATTERN = Pattern.compile(
        "^[^\\s@]+" +      // Une ou plusieurs caractères (hors espace et @) avant le @
        "@" +              // Un caractère @
        "[^\\s@]+" +       // Une ou plusieurs caractères (hors espace et @) pour le domaine
        "\\." +            // Un point
        "[^\\s@]+$"        // Une ou plusieurs caractères (hors espace et @) pour l'extension
    );

    public Email {
        Objects.requireNonNull(value);

        String normalizedValue = value.toLowerCase(Locale.ROOT);

        if (!EMAIL_PATTERN.matcher(normalizedValue).matches()) {
            throw new InvalidEmailException();
        }

        value = normalizedValue;
    }
}