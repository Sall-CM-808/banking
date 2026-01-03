/*
package com.curium808.banking.config;

import com.curium808.banking.repositories.UsersRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private static final Logger logger = LoggerFactory.getLogger(JwtAuthenticationFilter.class);
    private static final String BEARER = "Bearer ";
    private final UsersRepository usersRepository;
    private final JwtUtils jwtUtils;
    private final String AUTHORIZATION_HEADER = "Authorization";

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        String authHeader = request.getHeader(AUTHORIZATION_HEADER);
        String userEmail = null;
        String jwt = null;

        // Vérification de l'en-tête d'autorisation
        if (authHeader == null || !authHeader.startsWith(BEARER)) {
            filterChain.doFilter(request, response);
            return;
        }

        jwt = authHeader.substring(BEARER.length());
        userEmail = jwtUtils.extractUsername(jwt);

        // Authentification de l'utilisateur
        if (userEmail != null && SecurityContextHolder.getContext().getAuthentication() == null) {
            UserDetails userDetails = usersRepository.findByEmail(userEmail)
                    .orElseThrow(() -> new EntityNotFoundException("Utilisateur non trouvé lors de la validation du JWT"));

            // Vérification si l'utilisateur est désactivé
            if (userDetails.isEnabled()) {
                if (jwtUtils.isTokenValid(jwt, userDetails)) {
                    UsernamePasswordAuthenticationToken authToken =
                            new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
                    authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                    SecurityContextHolder.getContext().setAuthentication(authToken);
                } else {
                    logger.warn("JWT non valide pour l'utilisateur : {}", userEmail);
                    response.setStatus(HttpServletResponse.SC_FORBIDDEN); // Code d'état 403 si le token n'est pas valide
                    return;
                }
            } else {
                logger.warn("Utilisateur désactivé : {}", userEmail);
                response.setStatus(HttpServletResponse.SC_FORBIDDEN); // Code d'état 403 si désactivé
                return;
            }
        }

        // Passer au filtre suivant dans la chaîne
        filterChain.doFilter(request, response);
    }
}
*/
