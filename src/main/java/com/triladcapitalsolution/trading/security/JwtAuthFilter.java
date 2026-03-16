package com.triladcapitalsolution.trading.security;

import com.triladcapitalsolution.trading.config.UserDetailsServiceImpl;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

// Runs once per request - intercepts every HTTP call and checks for a valid JWT in the Authorization header
// Sits between the client and the controllers; wired into SecurityConfig
@Component
public class JwtAuthFilter extends OncePerRequestFilter {

    // JwtUtil validates and parses the token; UserDetailsServiceImpl loads the user from DB
    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserDetailsServiceImpl userDetailsService;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {

        // Every JWT request must have "Authorization: Bearer <token>"
        final String authHeader = request.getHeader("Authorization");
        String username = null;
        String jwtToken = null;

        // Strip the "Bearer " prefix to get the raw token
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            jwtToken = authHeader.substring(7);
            try {
                username = jwtUtil.extractUsername(jwtToken);
            } catch (Exception e) {
                // Token is malformed or tampered - let the request continue unauthenticated
                logger.warn("JWT token extraction failed: " + e.getMessage());
            }
        }

        // Only authenticate if we have a username and no existing auth in the context
        if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
            UserDetails userDetails = userDetailsService.loadUserByUsername(username);

            // Let JwtUtil do the final validation (signature + expiry)
            if (jwtUtil.validateToken(jwtToken, userDetails)) {
                // Build a Spring Security auth object and store it in the context for this request
                UsernamePasswordAuthenticationToken authToken =
                        new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
                authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                SecurityContextHolder.getContext().setAuthentication(authToken);
            }
        }

        // Pass the request down the filter chain regardless
        filterChain.doFilter(request, response);
    }
}
