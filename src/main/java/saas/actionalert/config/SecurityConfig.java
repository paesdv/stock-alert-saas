package saas.actionalert.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.config.Customizer;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // Desliga proteção contra formulários externos para os nossos testes
                .authorizeHttpRequests(auth -> auth
                        .anyRequest().authenticated() // Bloqueia TUDO. Só entra quem fizer login!
                )
                .oauth2Login(Customizer.withDefaults()); // Liga o botão do Google automaticamente

        return http.build();
    }
}