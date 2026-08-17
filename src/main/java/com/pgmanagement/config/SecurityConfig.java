package com.pgmanagement.config;

import com.pgmanagement.security.JwtAuthenticationFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    public SecurityConfig(JwtAuthenticationFilter jwtAuthenticationFilter) {
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
    }

    @Bean
    public AuthenticationManager authenticationManager(
            UserDetailsService userDetailsService,
            PasswordEncoder passwordEncoder) {

        DaoAuthenticationProvider provider =
                new DaoAuthenticationProvider(userDetailsService);

        provider.setPasswordEncoder(passwordEncoder);

        return new ProviderManager(provider);
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        http
                .csrf(csrf -> csrf.disable())

                // =========================
                // EXCEPTION HANDLING
                // =========================
                .exceptionHandling(exception -> exception
                        .authenticationEntryPoint((request, response, authException) -> {

                            response.setStatus(HttpStatus.UNAUTHORIZED.value());
                            response.setContentType("application/json");

                            response.getWriter().write("""
                                    {
                                      "status": 401,
                                      "error": "Unauthorized",
                                      "message": "Invalid or expired JWT token"
                                    }
                                    """);
                        })
                )

                .authorizeHttpRequests(auth -> auth

                        // =========================
                        // PUBLIC + SWAGGER
                        // =========================
                        .requestMatchers(
                                "/api/users",
                                "/api/auth/login",
                                "/swagger-ui/**",
                                "/swagger-ui.html",
                                "/v3/api-docs/**"
                        ).permitAll()

                        // =========================
                        // PROPERTY APIs
                        // =========================
                        .requestMatchers(HttpMethod.POST, "/api/properties/**")
                        .hasAnyRole("OWNER", "ADMIN")

                        .requestMatchers(HttpMethod.GET, "/api/properties/**")
                        .authenticated()

                        .requestMatchers(HttpMethod.PUT, "/api/properties/**")
                        .hasAnyRole("OWNER", "ADMIN")

                        .requestMatchers(HttpMethod.DELETE, "/api/properties/**")
                        .hasAnyRole("OWNER", "ADMIN")

                        // =========================
                        // ROOM APIs
                        // =========================
                        .requestMatchers(HttpMethod.POST, "/api/rooms/**")
                        .hasAnyRole("OWNER", "ADMIN")

                        .requestMatchers(HttpMethod.GET, "/api/rooms/**")
                        .authenticated()

                        .requestMatchers(HttpMethod.PUT, "/api/rooms/**")
                        .hasAnyRole("OWNER", "ADMIN")

                        .requestMatchers(HttpMethod.DELETE, "/api/rooms/**")
                        .hasAnyRole("OWNER", "ADMIN")

                        // =========================
                        // BED APIs
                        // =========================
                        .requestMatchers(HttpMethod.POST, "/api/beds/**")
                        .hasAnyRole("OWNER", "ADMIN")

                        .requestMatchers(HttpMethod.GET, "/api/beds/**")
                        .authenticated()

                        .requestMatchers(HttpMethod.PUT, "/api/beds/**")
                        .hasAnyRole("OWNER", "ADMIN")

                        .requestMatchers(HttpMethod.DELETE, "/api/beds/**")
                        .hasAnyRole("OWNER", "ADMIN")

                        // =========================
                        // TENANT APIs
                        // =========================
                        .requestMatchers(HttpMethod.POST, "/api/tenants/**")
                        .hasAnyRole("OWNER", "ADMIN")

                        .requestMatchers(HttpMethod.GET, "/api/tenants/**")
                        .hasAnyRole("OWNER", "ADMIN")

                        .requestMatchers(HttpMethod.PUT, "/api/tenants/**")
                        .hasAnyRole("OWNER", "ADMIN")

                        .requestMatchers(HttpMethod.DELETE, "/api/tenants/**")
                        .hasAnyRole("OWNER", "ADMIN")

                        // =========================
                        // ALLOCATION APIs
                        // =========================
                        .requestMatchers(HttpMethod.POST, "/api/allocations/**")
                        .hasAnyRole("OWNER", "ADMIN")

                        .requestMatchers(HttpMethod.GET, "/api/allocations/**")
                        .hasAnyRole("OWNER", "ADMIN")

                        .requestMatchers(HttpMethod.PUT, "/api/allocations/**")
                        .hasAnyRole("OWNER", "ADMIN")

                        // =========================
                        // ADMIN APIs
                        // =========================
                        .requestMatchers("/api/admin/**")
                        .hasRole("ADMIN")

                        // =========================
                        // PAYMENT APIs
                        // =========================
                        .requestMatchers(HttpMethod.POST, "/api/payments/**")
                        .hasAnyRole("OWNER", "ADMIN")

                        .requestMatchers(HttpMethod.GET, "/api/payments/**")
                        .hasAnyRole("OWNER", "ADMIN")

                        .requestMatchers(HttpMethod.PUT, "/api/payments/**")
                        .hasAnyRole("OWNER", "ADMIN")

                        .requestMatchers(HttpMethod.DELETE, "/api/payments/**")
                        .hasAnyRole("OWNER", "ADMIN")

                        // =========================
                        // COMPLAINT APIs
                        // =========================
                        .requestMatchers(HttpMethod.POST, "/api/complaints/**")
                        .hasAnyRole("OWNER", "ADMIN")

                        .requestMatchers(HttpMethod.GET, "/api/complaints/**")
                        .hasAnyRole("OWNER", "ADMIN")

                        .requestMatchers(HttpMethod.PUT, "/api/complaints/**")
                        .hasAnyRole("OWNER", "ADMIN")

                        .requestMatchers(HttpMethod.DELETE, "/api/complaints/**")
                        .hasAnyRole("OWNER", "ADMIN")

                        // =========================
                        // DASHBOARD APIs
                        // =========================
                        .requestMatchers("/api/dashboard/**")
                        .hasAnyRole("OWNER", "ADMIN")

                        // =========================
                        // EVERYTHING ELSE
                        // =========================
                        .anyRequest()
                        .authenticated()
                )

                // =========================
                // JWT FILTER
                // =========================
                .addFilterBefore(
                        jwtAuthenticationFilter,
                        UsernamePasswordAuthenticationFilter.class
                );

        return http.build();
    }
}