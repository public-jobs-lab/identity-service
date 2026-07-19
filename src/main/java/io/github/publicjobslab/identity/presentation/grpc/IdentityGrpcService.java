package io.github.publicjobslab.identity.presentation.grpc;

import io.github.publicjobslab.identity.v1.IdentityServiceGrpc;
import org.springframework.stereotype.Service;

@Service
public final class IdentityGrpcService
        extends IdentityServiceGrpc.IdentityServiceImplBase {
}