package com.manzanascuidadoras.manzanas.security;

import com.auth0.jwt.interfaces.DecodedJWT;
import com.manzanascuidadoras.manzanas.repositories.UserRepository;
import com.manzanascuidadoras.manzanas.services.TokenService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

/**
 * Filtro de seguridad que se ejecuta una sola vez por petición.
 * Su responsabilidad es:
 * <ul>
 *   <li>Extraer el JWT del encabezado {@code Authorization}.</li>
 *   <li>Validar y decodificar el token.</li>
 *   <li>Recuperar el usuario desde la base de datos.</li>
 *   <li>Registrar la autenticación en el contexto de seguridad de Spring.</li>
 * </ul>
 */
@Component
@RequiredArgsConstructor
public class SecurityFilter extends OncePerRequestFilter {

    private final TokenService tokenService;     // servicio para validar/decodificar el JWT
    private final UserRepository userRepository; // acceso a usuarios en BD

    /**
     * Intercepta la petición antes de llegar al controlador y aplica la lógica de seguridad.
     */
    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {

        // 1. Extraer el token del header Authorization
        String authHeader = request.getHeader("Authorization");

        // Si no hay header o no empieza con "Bearer ", continuar sin autenticar
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        // 2. Obtener el token sin el prefijo "Bearer "
        String token = authHeader.substring(7);

        // Validar y decodificar el token
        DecodedJWT decoded = tokenService.validateToken(token);
        String email = decoded.getSubject(); // el subject del token es el email del usuario

        // 3. Buscar al usuario en la base de datos
        var user = userRepository.findByEmail(email).orElse(null);

        // 4. Si el usuario existe y aún no hay autenticación en el contexto, registrarla
        if (user != null && SecurityContextHolder.getContext().getAuthentication() == null) {
            var authToken = new UsernamePasswordAuthenticationToken(
                    user,
                    null,
                    user.getAuthorities()
            );
            authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
            SecurityContextHolder.getContext().setAuthentication(authToken);
        }

        // 5. Continuar con el resto de filtros
        filterChain.doFilter(request, response);
    }
}
