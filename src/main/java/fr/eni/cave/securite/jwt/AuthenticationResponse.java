package fr.eni.cave.securite.jwt;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Data

public class AuthenticationResponse {

    private String token;

}
