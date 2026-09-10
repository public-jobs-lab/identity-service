package io.github.publicjobslab.identity.user.domain.repository;

import io.github.publicjobslab.identity.user.domain.model.Email;
import io.github.publicjobslab.identity.user.domain.model.User;

public interface UserRepository {

    boolean existsByEmail(Email email);

    void save(User user);
}
