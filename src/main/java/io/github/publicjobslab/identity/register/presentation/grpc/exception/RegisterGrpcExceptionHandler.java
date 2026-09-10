package io.github.publicjobslab.identity.register.presentation.grpc.exception;

import io.github.publicjobslab.identity.user.domain.exception.EmailAlreadyUsedException;
import io.github.publicjobslab.identity.user.domain.exception.InvalidEmailException;
import io.github.publicjobslab.identity.user.domain.exception.InvalidPlainPasswordException;
import io.grpc.Status;
import io.grpc.StatusException;
import org.jspecify.annotations.Nullable;
import org.springframework.grpc.server.exception.GrpcExceptionHandler;
import org.springframework.stereotype.Component;

@Component
public final class RegisterGrpcExceptionHandler
    implements GrpcExceptionHandler {

    @Override
    public @Nullable StatusException handleException(Throwable exception) {
        return switch (exception) {
            case InvalidEmailException invalidEmail ->
                invalidArgument(invalidEmail);

            case InvalidPlainPasswordException invalidPassword ->
                invalidArgument(invalidPassword);

            case EmailAlreadyUsedException emailAlreadyUsed ->
                alreadyExists(emailAlreadyUsed);

            default -> null;
        };
    }

    private StatusException invalidArgument(RuntimeException exception) {
        return Status.INVALID_ARGUMENT
            .withDescription(exception.getMessage())
            .asException();
    }

    private StatusException alreadyExists(RuntimeException exception) {
        return Status.ALREADY_EXISTS
            .withDescription(exception.getMessage())
            .asException();
    }
}