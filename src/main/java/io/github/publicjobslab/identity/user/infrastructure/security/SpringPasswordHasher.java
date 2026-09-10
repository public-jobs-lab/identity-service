package io.github.publicjobslab.identity.user.infrastructure.security;

import io.github.publicjobslab.identity.user.domain.model.PasswordHash;
import io.github.publicjobslab.identity.user.domain.model.PlainPassword;
import io.github.publicjobslab.identity.user.domain.service.PasswordHasher;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public final class SpringPasswordHasher implements PasswordHasher {

    private final PasswordEncoder passwordEncoder;

    public SpringPasswordHasher(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public PasswordHash hash(PlainPassword plainPassword) {
        return new PasswordHash(
            passwordEncoder.encode(plainPassword.value())
        );
    }

    @Override
    public boolean matches(
        PlainPassword plainPassword,
        PasswordHash passwordHash
    ) {
        return passwordEncoder.matches(
            plainPassword.value(),
            passwordHash.value()
        );
    }
}