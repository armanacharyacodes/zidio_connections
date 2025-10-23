package com.zidio_connections.zidio_connections.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableMethodSecurity(prePostEnabled = true)
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }

    @Configuration
    @Order(1)
    public static class PermitAllConfig {
        @Bean
        SecurityFilterChain tempChain(HttpSecurity http) throws Exception {
            http
                    .securityMatcher("/api/auth/login", "/api/auth/register")
                    .csrf(AbstractHttpConfigurer::disable)
                    .authorizeHttpRequests(a -> a.anyRequest().permitAll());
            return http.build();
        }
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http,
                                                   JwtFilter jwtFilter) throws Exception {

        http
                .csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(
                                "/dashboard", "/chooseRole", "/registerRole",
                                "/admin/**",
                                "/jobseeker/**",
                                "/recruiter/**",
                                "/forgot-password",
                                "/jobseeker/editProfile",
                                "/css/**", "/js/**", "/images/**", "/WEB-INF/views/**"
                        ).permitAll()
                        .requestMatchers(
                                "/api/auth/**",
                                "/api/admin/**",
                                "/api/jobseekers/**",
                                "/api/recruiters/**",
                                "/api/jobPosts/**",
                                "/api/notifications/**",
                                "/api/upload/**",
                                "/api/dashboard/**",
                                "/api/applications/**",
                                "/api/subscriptions/**",
                                "/api/payments/**",
                                "/api/plans/**",
                                "/api/invoice"
                        ).permitAll()
                        .anyRequest().authenticated()
                )
                .sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}