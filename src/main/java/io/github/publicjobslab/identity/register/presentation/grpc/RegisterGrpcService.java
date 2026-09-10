package io.github.publicjobslab.identity.register.presentation.grpc;

import io.github.publicjobslab.identity.register.application.command.RegisterUserCommand;
import io.github.publicjobslab.identity.register.application.handler.RegisterUserHandler;
import io.github.publicjobslab.identity.v1.IdentityServiceGrpc;
import io.github.publicjobslab.identity.v1.RegisterRequest;
import io.github.publicjobslab.identity.v1.RegisterResponse;
import io.grpc.stub.StreamObserver;
import org.springframework.grpc.server.service.GrpcService;

@GrpcService
public final class RegisterGrpcService
    extends IdentityServiceGrpc.IdentityServiceImplBase {

    private final RegisterRequestValidator validator;
    private final RegisterGrpcMapper mapper;
    private final RegisterUserHandler handler;

    public RegisterGrpcService(
        RegisterRequestValidator validator,
        RegisterGrpcMapper mapper,
        RegisterUserHandler handler
    ) {
        this.validator = validator;
        this.mapper = mapper;
        this.handler = handler;
    }

    @Override
    public void register(
        RegisterRequest request,
        StreamObserver<RegisterResponse> responseObserver
    ) {
        validator.validate(request);

        RegisterUserCommand command = mapper.toCommand(request);

        handler.handle(command);

        responseObserver.onNext(RegisterResponse.getDefaultInstance());
        responseObserver.onCompleted();
    }
}