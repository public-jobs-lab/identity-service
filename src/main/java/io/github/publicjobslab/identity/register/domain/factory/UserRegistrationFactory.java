package io.github.publicjobslab.identity.register.domain.factory;

import io.github.publicjobslab.identity.user.domain.model.Email;
import io.github.publicjobslab.identity.user.domain.model.PasswordHash;
import io.github.publicjobslab.identity.user.domain.model.User;

public interface UserRegistrationFactory {

    User create(
        Email email,
        PasswordHash passwordHash
    );
}