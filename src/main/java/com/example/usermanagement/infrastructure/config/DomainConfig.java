package com.example.usermanagement.infrastructure.config;

import com.example.usermanagement.domain.repository.UserRepository;
import com.example.usermanagement.domain.service.UserDomainService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuration for Domain layer beans
 */
@Configuration
public class DomainConfig {

    @Bean
    public UserDomainService userDomainService(UserRepository userRepository) {
        return new UserDomainService(userRepository);
    }
}
