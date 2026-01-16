package fr.eni.cave.securite;

import fr.eni.cave.securite.jwt.JwtAuthenticationFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.SessionManagementConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.session.SessionCreationEvent;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import javax.sql.DataSource;

@EnableWebSecurity
@Configuration
public class WebSecurityConfig {

    @Autowired
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests((authorize) -> authorize
                                .requestMatchers("/caveavin/auth").permitAll()
                                .requestMatchers(HttpMethod.GET,"/caveavin/bouteilles").authenticated()
                                .requestMatchers(HttpMethod.GET, "/caveavin/paniers/**").hasAnyRole("CLIENT", "OWNER")
//                                .requestMatchers(HttpMethod.POST, "/caveavin/paniers/*").hasAnyRole( "OWNER")
//                                .requestMatchers(HttpMethod.PUT, "/caveavin/paniers/*").hasAnyRole( "CLIENT")
//                                .requestMatchers(HttpMethod.POST, "/caveavin/bouteilles/*").hasAnyRole("OWNER")
//                                .requestMatchers(HttpMethod.PUT, "/caveavin/bouteilles/*").hasAnyRole( "OWNER")
//                                .requestMatchers(HttpMethod.GET, "/caveavin/bouteilles").permitAll()
                )
                .httpBasic(Customizer.withDefaults())
                .formLogin(Customizer.withDefaults())
                .csrf(csrf -> csrf.disable())
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class)
                .sessionManagement(sessionManagement ->
                        sessionManagement.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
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
