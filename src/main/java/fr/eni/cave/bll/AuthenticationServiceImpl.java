package fr.eni.cave.bll;

import fr.eni.cave.dal.UtilisateurRepository;
import fr.eni.cave.securite.JwtService;
import fr.eni.cave.securite.jwt.AuthenticationRequest;
import fr.eni.cave.securite.jwt.AuthenticationResponse;
import lombok.AllArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
public class AuthenticationServiceImpl implements AuthenticationService {


    private AuthenticationManager authenticationManager;

    private UtilisateurRepository utilisateurRepository;

    private JwtService jwtService;

    @Override
    public AuthenticationResponse authenticationResponse(AuthenticationRequest authenticationRequest) {
        // Appel de spring security
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        authenticationRequest.getPseudo(),
                        authenticationRequest.getPassword()
                )
        );

        // Appel du service de génération du token

        String jwt = jwtService.generateToken(authenticationRequest.getPseudo());
        return new AuthenticationResponse(jwt);
    }
}
