package com.printopia.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.config.http.SessionCreationPolicy;

@Configuration
public class SecurityExtensionConfig {

    @Bean
    @Order(1) // Ensures this filter chain is evaluated before the main SecurityConfig (which is usually @Order(100) or default)
    public SecurityFilterChain extensionSecurityFilterChain(HttpSecurity http) throws Exception {
        http
            .securityMatcher("/api/integration/checkout/**", "/api/media/**")
            .csrf(csrf -> csrf.disable())
            .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/integration/checkout/whatsapp-order").authenticated()
                .requestMatchers("/api/media/optimize").permitAll()
                .anyRequest().authenticated()
            );

        return http.build();
    }
}
