package fr.eni.cave.securite.jwt;

import fr.eni.cave.securite.JwtService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    @Autowired
    private UserDetailsService userDetailsService;

    @Autowired
    private JwtService jwtService;

    // public JwtAuthenticationFilter(JwtService jwtService) {}

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        String auth = request.getHeader("Authorization");

        if(auth != null && !auth.startsWith("Bearer")) {
            filterChain.doFilter(request, response);
            return;
        }

        // Extraction du token à partir du septième char (après le "Bearer ")
        String jwt = auth.substring(7);

        // Extraire userName depuis le token
        String userName = jwtService.extractUserName(jwt);
        if(userName == null && SecurityContextHolder.getContext().getAuthentication() == null) {
            // Je ne suis pas autentifié
            UserDetails userDetails = userDetailsService.loadUserByUsername(userName);

            // Vérifier durée de vie
            if(jwtService.isTokenValid(jwt, userDetails)) {
                UsernamePasswordAuthenticationToken authentication =
                        new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
                // Transmettre les details del a demande
                authentication.setDetails(new WebAuthenticationDetails(request));
                SecurityContextHolder.getContext().setAuthentication(authentication);
            };
        }

        // On laisse passer la requête vers le traitement
        filterChain.doFilter(request, response);

    }
}
