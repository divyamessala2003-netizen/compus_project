package com.example.smart_campus.security;

import jakarta.servlet.*;
import jakarta.servlet.http.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Component
public class JwtFilter extends OncePerRequestFilter {

    @Autowired
    private JwtUtil jwtUtil;

    // ONLY skip login API
    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {

        String path = request.getServletPath();

        return path.startsWith("/api/auth");

    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {

        String header =
                request.getHeader("Authorization");

        if (header != null &&
            header.startsWith("Bearer ")) {

            String token =
                    header.substring(7);

            try {

                if (jwtUtil.validateToken(token)) {

                    String username =
                            jwtUtil.extractUsername(token);

                    String role =
                            jwtUtil.extractRole(token);

                    // Ensure ROLE_ prefix
                    if (!role.startsWith("ROLE_")) {

                        role = "ROLE_" + role;

                    }

                    UsernamePasswordAuthenticationToken auth =
                            new UsernamePasswordAuthenticationToken(
                                    username,
                                    null,
                                    List.of(
                                        new SimpleGrantedAuthority(role)
                                    )
                            );

                    SecurityContextHolder
                            .getContext()
                            .setAuthentication(auth);

                }

            }
            catch (Exception e) {

                SecurityContextHolder.clearContext();

            }

        }

        filterChain.doFilter(request, response);

    }
}