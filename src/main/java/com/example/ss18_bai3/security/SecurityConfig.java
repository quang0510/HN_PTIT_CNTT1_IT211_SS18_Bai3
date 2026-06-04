package com.example.ss18_bai3.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http) throws Exception {

        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth

                        .requestMatchers(
                                HttpMethod.POST, "/api/orders")
                        .hasRole("CUSTOMER")

                        .requestMatchers(
                                HttpMethod.GET, "/api/orders/my")
                        .hasRole("CUSTOMER")

                        .requestMatchers(
                                HttpMethod.GET, "/api/orders")
                        .hasAnyRole("STAFF", "ADMIN")

                        .requestMatchers(
                                HttpMethod.PUT, "/api/orders/*/status")
                        .hasRole("STAFF")

                        .anyRequest()
                        .authenticated()
                )
                .httpBasic(Customizer.withDefaults());

        return http.build();
    }

    @Bean
    public UserDetailsService userDetailsService() {

        return new InMemoryUserDetailsManager(

                User.builder()
                        .username("admin")
                        .password("{noop}admin123")
                        .roles("ADMIN")
                        .build(),

                User.builder()
                        .username("staff")
                        .password("{noop}staff123")
                        .roles("STAFF")
                        .build(),

                User.builder()
                        .username("customer")
                        .password("{noop}user123")
                        .roles("CUSTOMER")
                        .build()
        );
    }
}