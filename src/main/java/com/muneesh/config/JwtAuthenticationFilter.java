package com.muneesh.config;

import com.muneesh.entity.Irctc_users;
import com.muneesh.service.Irctc_userservice;
import io.jsonwebtoken.io.IOException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    @Autowired
    private Jwt jwt;

    @Autowired
    @Lazy
    private Irctc_userservice service;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException, java.io.IOException {

        String path = request.getRequestURI();

        // Skip JWT validation for public endpoints
        if (path.startsWith("/api/login") || path.startsWith("/api/signup") || path.startsWith("/trains/search")) {
            filterChain.doFilter(request, response);
            return;
        }

        String authHeader = request.getHeader("Authorization");
        String token = null;
        String userid = null;

        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            token = authHeader.substring(7);

            try {
                userid = jwt.extractUserid(token);
            } catch (Exception e) {
                // Return 401 if token is invalid
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                response.getWriter().write("Invalid Token");
                return;
            }

            if (userid != null && SecurityContextHolder.getContext().getAuthentication() == null) {
                Irctc_users user = service.getByUserid(userid);

                if (user != null && jwt.validatetoken(token, userid)) {
                    String role = jwt.extractRole(token);

                    UserDetails details = User.withUsername(user.getUserid())
                            .password(user.getPassword())
                            .authorities("ROLE_"+role)
                            .build();

                    UsernamePasswordAuthenticationToken authToken =
                            new UsernamePasswordAuthenticationToken(
                                    details,
                                    null,
                                    details.getAuthorities()
                            );

                    SecurityContextHolder.getContext().setAuthentication(authToken);
                } else {
                    // Invalid token for user
                    response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                    response.getWriter().write("Unauthorized");
                    response.setContentType("application/json");
                    return;
                }
            }
        }

        // Always continue the filter chain for valid or public requests
        filterChain.doFilter(request, response);
    }
}
