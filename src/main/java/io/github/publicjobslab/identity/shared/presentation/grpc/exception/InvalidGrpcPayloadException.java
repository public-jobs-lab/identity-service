package io.github.publicjobslab.identity.shared.presentation.grpc.exception;

public final class InvalidGrpcPayloadException extends RuntimeException {

    private static final String MESSAGE = "La requête est invalide.";

    public InvalidGrpcPayloadException() {
        super(MESSAGE);
    }
}