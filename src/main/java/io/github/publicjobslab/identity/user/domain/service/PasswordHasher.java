package io.github.publicjobslab.identity.user.domain.service;

import io.github.publicjobslab.identity.user.domain.model.PasswordHash;
import io.github.publicjobslab.identity.user.domain.model.PlainPassword;

public interface PasswordHasher {

    PasswordHash hash(PlainPassword plainPassword);

    boolean matches(
        PlainPassword plainPassword,
        PasswordHash passwordHash
    );
}