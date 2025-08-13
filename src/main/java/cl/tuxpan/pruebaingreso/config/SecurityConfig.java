package cl.tuxpan.pruebaingreso.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf().disable()  // Deshabilita CSRF para pruebas (puedes habilitarlo después si lo necesitas)
                .authorizeRequests()
                .requestMatchers("/api/v1/*").permitAll()
                .requestMatchers("/api/v1/item").permitAll()
                .requestMatchers("/api/v1/apuesta").permitAll()
                .anyRequest().authenticated()  // Resto de los endpoints requieren autenticación
                .and()
                .formLogin().disable();  // Deshabilitar login por formulario si no lo usas

        return http.build();
    }
}
