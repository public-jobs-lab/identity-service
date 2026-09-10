package io.github.publicjobslab.identity.register.infrastructure.factory;

import org.springframework.stereotype.Component;

import io.github.publicjobslab.identity.register.domain.factory.UserRegistrationFactory;
import io.github.publicjobslab.identity.user.domain.model.Email;
import io.github.publicjobslab.identity.user.domain.model.PasswordHash;
import io.github.publicjobslab.identity.user.domain.model.Role;
import io.github.publicjobslab.identity.user.domain.model.User;

import java.time.Clock;
import java.time.Instant;
import java.util.Set;
import java.util.UUID;

@Component
public final class SpringUserRegistrationFactory
    implements UserRegistrationFactory {

    private final Clock clock;

    public SpringUserRegistrationFactory(Clock clock) {
        this.clock = clock;
    }

    @Override
    public User create(
        Email email,
        PasswordHash passwordHash
    ) {
        Instant now = clock.instant();

        return new User(
            UUID.randomUUID(),
            email,
            passwordHash,
            Set.of(Role.CANDIDATE),
            false,
            now,
            null
        );
    }
}