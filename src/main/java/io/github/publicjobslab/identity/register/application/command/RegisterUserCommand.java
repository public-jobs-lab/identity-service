package io.github.publicjobslab.identity.register.application.command;

import io.github.publicjobslab.identity.user.domain.model.Email;
import io.github.publicjobslab.identity.user.domain.model.PlainPassword;

public record RegisterUserCommand(
    Email email,
    PlainPassword password
) {
}