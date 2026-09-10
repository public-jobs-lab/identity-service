package io.github.publicjobslab.identity.register.presentation.grpc;

import com.google.protobuf.UnknownFieldSet;
import io.github.publicjobslab.identity.shared.presentation.grpc.exception.InvalidGrpcPayloadException;
import io.github.publicjobslab.identity.v1.RegisterRequest;
import org.springframework.stereotype.Component;

@Component
final class RegisterRequestValidator {

    void validate(RegisterRequest request) {
        rejectUnknownFields(request);
    }

    private void rejectUnknownFields(RegisterRequest request) {
        UnknownFieldSet unknownFields = request.getUnknownFields();

        if (!unknownFields.asMap().isEmpty()) {
            throw new InvalidGrpcPayloadException();
        }
    }
}