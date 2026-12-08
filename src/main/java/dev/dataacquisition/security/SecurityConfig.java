package dev.dataacquisition.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;

import dev.dataacquisition.customer.CustomerRepository;

/**
 * SecurityConfig
 */
@Configuration
public class SecurityConfig {

    @Bean
    UserDetailsService userDetailsService(CustomerRepository customers) {
        return username -> customers.findByEmail(username)
                .map(customer -> User.builder()
                        .username(customer.getEmail())
                        .password(customer.getPasswordHash())
                        .roles(customer.getRole())
                        .build())
                .orElseThrow(() -> new UsernameNotFoundException(username));
    }

    @Bean
    PasswordEncoder passwordEncoder() {
        return PasswordEncoderFactories.createDelegatingPasswordEncoder();
    }
}