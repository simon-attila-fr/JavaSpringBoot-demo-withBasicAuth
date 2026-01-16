package fr.eni.cave.controller;

import fr.eni.cave.bll.AuthenticationService;
import fr.eni.cave.securite.jwt.AuthenticationRequest;
import fr.eni.cave.securite.jwt.AuthenticationResponse;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@AllArgsConstructor
@RestController
@RequestMapping("/caveavin/auth")
public class AuthenticationController {

    private AuthenticationService authenticationService;

    @PostMapping
    public ResponseEntity<AuthenticationResponse> authenticationResponse(@RequestBody AuthenticationRequest authenticationRequest) {
        // Appel du service d'authentification
        AuthenticationResponse authenticationResponse = authenticationService.authenticationResponse(authenticationRequest);

        return new ResponseEntity<>(authenticationResponse, HttpStatus.OK);
    };

}
