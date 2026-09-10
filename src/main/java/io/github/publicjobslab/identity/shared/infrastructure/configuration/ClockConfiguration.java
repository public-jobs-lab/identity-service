package io.github.publicjobslab.identity.shared.infrastructure.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Clock;

@Configuration(proxyBeanMethods = false)
public final class ClockConfiguration {

    @Bean
    Clock clock() {
        return Clock.systemUTC();
    }

}