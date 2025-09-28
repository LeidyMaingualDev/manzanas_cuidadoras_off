package com.manzanascuidadoras.manzanas.security;

import com.manzanascuidadoras.manzanas.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

/**
 * Configuración central de seguridad con Spring Security.
 * Define cómo se autentican los usuarios, cómo se gestionan las sesiones,
 * y qué endpoints requieren autorización.
 */
@Configuration
@RequiredArgsConstructor // inyecta automáticamente securityFilter y userRepository
public class SecurityConfig {

    private final SecurityFilter securityFilter; // filtro personalizado para validar JWT
    private final UserRepository userRepository; // acceso a usuarios en la base de datos

    /**
     * Configura las reglas de seguridad HTTP:
     * - Desactiva CSRF (porque usamos JWT en lugar de sesiones por formulario).
     * - Define qué endpoints son públicos y cuáles requieren autenticación.
     * - Indica que la aplicación es stateless (sin sesiones en servidor).
     * - Añade nuestro filtro JWT antes del filtro estándar de Spring.
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/auth/**").permitAll() // login/registro → acceso libre
                        .anyRequest().authenticated()             // lo demás requiere JWT válido
                )
                .sessionManagement(sess -> sess.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .addFilterBefore(securityFilter, UsernamePasswordAuthenticationFilter.class)
                .build();
    }

    /**
     * Servicio para cargar usuarios desde la base de datos usando el email.
     * Spring Security lo utiliza internamente durante la autenticación.
     */
    @Bean
    public UserDetailsService userDetailsService() {
        return username -> userRepository.findByEmail(username)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
    }

    /**
     * Proveedor de autenticación que usa:
     * - userDetailsService() para localizar usuarios.
     * - passwordEncoder() para validar la contraseña.
     */
    @Bean
    public AuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(userDetailsService());
        provider.setPasswordEncoder(passwordEncoder());
        return provider;
    }

    /**
     * AuthenticationManager es el orquestador de la autenticación en Spring Security.
     * Se obtiene desde la configuración automática de Spring y delega en el AuthenticationProvider.
     */
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    /**
     * Codificador de contraseñas basado en BCrypt (recomendado por Spring Security).
     * Se utiliza tanto al registrar usuarios como al validar credenciales.
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
