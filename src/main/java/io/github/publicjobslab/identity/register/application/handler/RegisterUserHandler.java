package io.github.publicjobslab.identity.register.application.handler;

import io.github.publicjobslab.identity.register.application.command.RegisterUserCommand;
import io.github.publicjobslab.identity.register.domain.factory.UserRegistrationFactory;
import io.github.publicjobslab.identity.user.domain.exception.EmailAlreadyUsedException;
import io.github.publicjobslab.identity.user.domain.repository.UserRepository;
import io.github.publicjobslab.identity.user.domain.service.PasswordHasher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public final class RegisterUserHandler {

    private final UserRepository userRepository;
    private final PasswordHasher passwordHasher;
    private final UserRegistrationFactory userRegistrationFactory;

    public RegisterUserHandler(
        UserRepository userRepository,
        PasswordHasher passwordHasher,
        UserRegistrationFactory userRegistrationFactory
    ) {
        this.userRepository = userRepository;
        this.passwordHasher = passwordHasher;
        this.userRegistrationFactory = userRegistrationFactory;
    }

    @Transactional
    public void handle(RegisterUserCommand command) {
        if (userRepository.existsByEmail(command.email())) {
            throw new EmailAlreadyUsedException();
        }

        userRepository.save(
            userRegistrationFactory.create(
                command.email(),
                passwordHasher.hash(command.password())
            )
        );
    }
}