package com.vignova.portal.auth.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import com.vignova.portal.auth.service.JwtService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

/**
 * Reads "Authorization: Bearer <token>", validates it, and populates
 * Spring Security's SecurityContext so @PreAuthorize checks downstream
 * work. Per the Application Architecture doc (Section 10) — this is
 * the Phase 2 replacement for AdminAuthFilter's shared-token approach.
 * Controllers never reference this class directly; they depend on
 * Spring Security's abstractions, which is what made this swap possible
 * without touching a single Controller.
 */
@Component
public class JwtAuthFilter extends OncePerRequestFilter {

    private final JwtService jwtService;

    public JwtAuthFilter(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        String header = request.getHeader("Authorization");
        if (header != null && header.startsWith("Bearer ")) {
            String token = header.substring(7);
            try {
                Claims claims = jwtService.parse(token);
                if (!jwtService.isRefreshToken(claims)) {
                    String email = claims.getSubject();
                    String role = (String) claims.get("role");
                    var authToken = new UsernamePasswordAuthenticationToken(
                            email, null, List.of(new SimpleGrantedAuthority("ROLE_" + role))
                    );
                    SecurityContextHolder.getContext().setAuthentication(authToken);
                }
            } catch (JwtException | IllegalArgumentException invalidToken) {
                // Leave the SecurityContext unauthenticated — Spring Security's
                // access rules (SecurityConfig) turn that into a 401/403 downstream.
                SecurityContextHolder.clearContext();
            }
        }

        filterChain.doFilter(request, response);
    }
}
