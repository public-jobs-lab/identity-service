package io.github.publicjobslab.identity.register.domain.event;

import io.github.publicjobslab.identity.shared.domain.event.DomainEvent;
import io.github.publicjobslab.identity.user.domain.model.Email;
import io.github.publicjobslab.identity.user.domain.model.User;

import java.time.Instant;
import java.util.UUID;

public record UserRegisteredEvent(
    UUID stableId,
    Email email,
    Instant occurredAt
) implements DomainEvent {

    private static final String TYPE = "identity.user.registered.v1";

    public static UserRegisteredEvent from(User user) {
        return new UserRegisteredEvent(
            user.stableId(),
            user.email(),
            user.createdAt()
        );
    }

    @Override
    public String type() {
        return TYPE;
    }

    @Override
    public UUID aggregateId() {
        return stableId;
    }
}