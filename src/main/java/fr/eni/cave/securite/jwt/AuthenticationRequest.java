package fr.eni.cave.securite.jwt;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Data
@EqualsAndHashCode(of = {"pseudo"})

public class AuthenticationRequest {

    private String pseudo;

    private String password;

}
