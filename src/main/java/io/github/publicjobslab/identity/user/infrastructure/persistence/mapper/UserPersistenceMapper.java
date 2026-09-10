package io.github.publicjobslab.identity.user.infrastructure.persistence.mapper;

import io.github.publicjobslab.identity.user.domain.model.Email;
import io.github.publicjobslab.identity.user.domain.model.PasswordHash;
import io.github.publicjobslab.identity.user.domain.model.User;
import io.github.publicjobslab.identity.user.infrastructure.persistence.entity.JpaUserEntity;
import org.springframework.stereotype.Component;

@Component
public final class UserPersistenceMapper {

    public JpaUserEntity toEntity(User user) {
        return new JpaUserEntity(
            user.stableId(),
            user.email().value(),
            user.passwordHash().value(),
            user.roles(),
            user.isEmailVerified(),
            user.createdAt(),
            user.updatedAt()
        );
    }

    public User toDomain(JpaUserEntity entity) {
        return new User(
            entity.getStableId(),
            new Email(entity.getEmail()),
            new PasswordHash(entity.getPasswordHash()),
            entity.getRoles(),
            entity.isEmailVerified(),
            entity.getCreatedAt(),
            entity.getUpdatedAt()
        );
    }
}