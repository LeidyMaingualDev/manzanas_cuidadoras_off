package com.manzanascuidadoras.manzanas.services;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.manzanascuidadoras.manzanas.entities.users.User;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

/**
 * Servicio encargado de la generación, validación y decodificación de tokens JWT.
 */
@Service
public class TokenService {

    /** Clave secreta inyectada desde application.properties */
    @Value("${jwt.secret}")
    private String secretKey;

    /** Tiempo de expiración del token (en horas) */
    private final int expirationHours = 2;

    /**
     * Genera un token JWT firmado para el usuario especificado.
     *
     * @param user Usuario autenticado
     * @return token JWT firmado y con fecha de expiración
     */
    public String generateToken(User user) {
        Instant now = Instant.now();
        Instant expiration = now.plus(expirationHours, ChronoUnit.HOURS);

        return JWT.create()
                .withSubject(user.getEmail())             // identificador principal (username/email)
                .withClaim("role", user.getRole().name()) // se incluye el rol como claim
                .withIssuedAt(now)                        // fecha de emisión
                .withExpiresAt(expiration)                // fecha de expiración
                .sign(Algorithm.HMAC256(secretKey));      // firma con HMAC256 + secretKey
    }

    /**
     * Valida que el token esté correctamente firmado y no esté expirado.
     *
     * @param token JWT recibido en la request
     * @return DecodedJWT con el contenido del token
     */
    public DecodedJWT validateToken(String token) {
        return JWT.require(Algorithm.HMAC256(secretKey))
                .build()
                .verify(token);
    }

    /**
     * Extrae el email (subject) de un token válido.
     *
     * @param token JWT válido
     * @return email del usuario
     */
    public String getEmailFromToken(String token) {
        return validateToken(token).getSubject();
    }
}
