package fr.eni.cave.bll;

import fr.eni.cave.securite.jwt.AuthenticationRequest;
import fr.eni.cave.securite.jwt.AuthenticationResponse;

public interface AuthenticationService {

    AuthenticationResponse authenticationResponse(AuthenticationRequest authenticationRequest);

}
