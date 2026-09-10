package io.github.publicjobslab.identity.shared.presentation.grpc.exception;

import io.grpc.Status;
import io.grpc.StatusException;
import org.jspecify.annotations.Nullable;
import org.springframework.grpc.server.exception.GrpcExceptionHandler;
import org.springframework.stereotype.Component;

@Component
public final class InvalidGrpcPayloadExceptionHandler
    implements GrpcExceptionHandler {

    @Override
    public @Nullable StatusException handleException(Throwable exception) {
        if (!(exception instanceof InvalidGrpcPayloadException invalidPayloadException)) {
            return null;
        }

        return Status.INVALID_ARGUMENT
            .withDescription(invalidPayloadException.getMessage())
            .asException();
    }
}