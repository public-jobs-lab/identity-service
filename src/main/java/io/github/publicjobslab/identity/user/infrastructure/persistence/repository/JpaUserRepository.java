package io.github.publicjobslab.identity.user.infrastructure.persistence.repository;

import io.github.publicjobslab.identity.user.domain.model.Email;
import io.github.publicjobslab.identity.user.domain.model.User;
import io.github.publicjobslab.identity.user.domain.repository.UserRepository;
import io.github.publicjobslab.identity.user.infrastructure.persistence.mapper.UserPersistenceMapper;
import org.springframework.stereotype.Repository;

@Repository
public class JpaUserRepository implements UserRepository {

    private final SpringDataUserRepository repository;
    private final UserPersistenceMapper mapper;

    public JpaUserRepository(
        SpringDataUserRepository repository,
        UserPersistenceMapper mapper
    ) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public boolean existsByEmail(Email email) {
        return repository.existsByEmail(email.value());
    }

    @Override
    public void save(User user) {
        repository.save(mapper.toEntity(user));
    }
}