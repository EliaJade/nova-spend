package io.github.eliajade.nova_spend.config;

import java.util.Optional;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
//TODO:update when added spring security
@Configuration
@EnableJpaAuditing(auditorAwareRef = "auditorProvider")
public class AuditConfig {

    @Bean
    public AuditorAware<String> auditorProvider() {
        // For now, since we have no login, we hardcode "system" or return empty.
        // Once we add Spring Security, we will update this to return the real username.
        return () -> Optional.of("SYSTEM_AGENT");
    }
}
