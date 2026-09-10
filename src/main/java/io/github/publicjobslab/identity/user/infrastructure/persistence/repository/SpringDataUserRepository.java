package io.github.publicjobslab.identity.user.infrastructure.persistence.repository;

import io.github.publicjobslab.identity.user.infrastructure.persistence.entity.JpaUserEntity;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

interface SpringDataUserRepository
    extends JpaRepository<JpaUserEntity, UUID> {

    boolean existsByEmail(String email);
}