package io.github.publicjobslab.identity.user.domain.model;

import java.time.Instant;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;

import io.github.publicjobslab.identity.user.domain.exception.UserMustHaveAtLeastOneRoleException;

public final class User {

    private final UUID stableId;
    private final Email email;
    private PasswordHash passwordHash;
    private final Set<Role> roles;
    private boolean emailVerified;
    private final Instant createdAt;
    private Instant updatedAt;

    public User(
        UUID stableId,
        Email email,
        PasswordHash passwordHash,
        Set<Role> roles,
        boolean emailVerified,
        Instant createdAt,
        Instant updatedAt
    ) {
        Objects.requireNonNull(roles);

        if (roles.isEmpty()) {
            throw new UserMustHaveAtLeastOneRoleException();
        }

        this.stableId = Objects.requireNonNull(stableId);
        this.email = Objects.requireNonNull(email);
        this.passwordHash = Objects.requireNonNull(passwordHash);
        this.roles = new HashSet<>(roles);
        this.emailVerified = emailVerified;
        this.createdAt = Objects.requireNonNull(createdAt);
        this.updatedAt = updatedAt;
    }

    public UUID stableId() {
        return stableId;
    }

    public Email email() {
        return email;
    }

    public PasswordHash passwordHash() {
        return passwordHash;
    }

    public Set<Role> roles() {
        return Set.copyOf(roles);
    }

    public boolean isEmailVerified() {
        return emailVerified;
    }

    public Instant createdAt() {
        return createdAt;
    }

    public Instant updatedAt() {
        return updatedAt;
    }

    public void verifyEmail(Instant now) {
        if (emailVerified) {
            return;
        }

        emailVerified = true;
        updatedAt = Objects.requireNonNull(now);
    }

    public void changePassword(
        PasswordHash passwordHash,
        Instant now
    ) {
        this.passwordHash = Objects.requireNonNull(passwordHash);
        updatedAt = Objects.requireNonNull(now);
    }

    public void grantRole(
        Role role,
        Instant now
    ) {
        if (roles.add(Objects.requireNonNull(role))) {
            updatedAt = Objects.requireNonNull(now);
        }
    }

    public void revokeRole(Role role, Instant now) {
        Role roleToRemove = Objects.requireNonNull(role);

        if (!roles.contains(roleToRemove)) {
            return;
        }

        if (roles.size() == 1) {
            throw new UserMustHaveAtLeastOneRoleException();
        }

        roles.remove(roleToRemove);
        updatedAt = Objects.requireNonNull(now);
    }
}