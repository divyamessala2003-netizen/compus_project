package com.example.smart_campus.config;

import com.example.smart_campus.security.JwtFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.*;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.*;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.*;

import java.util.List;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {

    @Autowired
    private JwtFilter jwtFilter;

    @Bean
    public SecurityFilterChain filter(HttpSecurity http) throws Exception {

        http
            .cors(cors -> cors.configurationSource(corsConfigurationSource()))

            .csrf(csrf -> csrf.disable())

            .sessionManagement(sm ->
                sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            )

            .authorizeHttpRequests(auth -> auth

                .requestMatchers("/api/auth/**").permitAll()
                .requestMatchers("/api/student/register").permitAll()
                .requestMatchers("/api/student/login").permitAll()

                .requestMatchers("/api/building/all").hasAnyRole("ADMIN", "TEACHER", "STUDENT")
                .requestMatchers("/api/building/add").hasRole("ADMIN")
                .requestMatchers("/api/building/update/**").hasRole("ADMIN")
                .requestMatchers("/api/building/delete/**").hasRole("ADMIN")

                .requestMatchers("/api/room/all").hasAnyRole("ADMIN", "TEACHER", "STUDENT")
                .requestMatchers("/api/room/add").hasRole("ADMIN")
                .requestMatchers("/api/room/update/**").hasRole("ADMIN")
                .requestMatchers("/api/room/delete/**").hasRole("ADMIN")

                .requestMatchers("/api/resource/all").hasAnyRole("ADMIN", "TEACHER", "STUDENT")
                .requestMatchers("/api/resource/add").hasRole("ADMIN")
                .requestMatchers("/api/resource/update/**").hasRole("ADMIN")
                .requestMatchers("/api/resource/delete/**").hasRole("ADMIN")

                .requestMatchers("/api/booking/**").hasAnyRole("ADMIN", "TEACHER", "STUDENT")

                .requestMatchers("/api/student/**").hasAnyRole("ADMIN", "TEACHER")

                .requestMatchers("/api/teacher/**").hasRole("ADMIN")

                .anyRequest().authenticated()
            );

        http.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {

        CorsConfiguration config = new CorsConfiguration();

        config.setAllowedOrigins(List.of("http://localhost:5173"));

        config.setAllowedMethods(List.of(
                "GET",
                "POST",
                "PUT",
                "DELETE",
                "OPTIONS"
        ));

        config.setAllowedHeaders(List.of("*"));

        config.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source =
                new UrlBasedCorsConfigurationSource();

        source.registerCorsConfiguration("/**", config);

        return source;
    }
}