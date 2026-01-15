package fr.eni.cave.securite;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import javax.sql.DataSource;

@EnableWebSecurity
@Configuration
public class WebSecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests((authorize) -> authorize
                                .requestMatchers(HttpMethod.GET,"/caveavin/bouteilles").permitAll()
                                .requestMatchers(HttpMethod.GET, "/caveavin/paniers/**").hasAnyRole("CLIENT", "OWNER")
//                                .requestMatchers(HttpMethod.POST, "/caveavin/paniers/*").hasAnyRole( "OWNER")
//                                .requestMatchers(HttpMethod.PUT, "/caveavin/paniers/*").hasAnyRole( "CLIENT")
//                                .requestMatchers(HttpMethod.POST, "/caveavin/bouteilles/*").hasAnyRole("OWNER")
//                                .requestMatchers(HttpMethod.PUT, "/caveavin/bouteilles/*").hasAnyRole( "OWNER")
//                                .requestMatchers(HttpMethod.GET, "/caveavin/bouteilles").permitAll()
                )
                .httpBasic(Customizer.withDefaults())
                .formLogin(Customizer.withDefaults())
                .csrf(csrf -> csrf.disable());
        return http.build();
    }

    @Bean
    UserDetailsManager users(DataSource dataSource) {

        JdbcUserDetailsManager users = new JdbcUserDetailsManager(dataSource);
        users.setUsersByUsernameQuery("select login, password, 1 from cav_user where login = ?");
        users.setAuthoritiesByUsernameQuery("select login, authority from cav_user where login = ?");
        return users;
    }
}
