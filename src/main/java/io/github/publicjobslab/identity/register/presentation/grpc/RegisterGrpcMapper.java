package io.github.publicjobslab.identity.register.presentation.grpc;

import io.github.publicjobslab.identity.register.application.command.RegisterUserCommand;
import io.github.publicjobslab.identity.user.domain.model.Email;
import io.github.publicjobslab.identity.user.domain.model.PlainPassword;
import io.github.publicjobslab.identity.v1.RegisterRequest;
import org.springframework.stereotype.Component;

@Component
final class RegisterGrpcMapper {

    RegisterUserCommand toCommand(RegisterRequest request) {
        return new RegisterUserCommand(
            new Email(request.getEmail()),
            new PlainPassword(request.getPassword())
        );
    }
}