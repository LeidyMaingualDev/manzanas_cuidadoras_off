package com.manzanascuidadoras.manzanas.entities.users.dtos;

import com.manzanascuidadoras.manzanas.entities.users.UserRole;
import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * DTO de respuesta para el proceso de autenticación.
 * <p>
 * Se utiliza cuando el login es exitoso y contiene la información
 * que será devuelta al cliente junto con el token JWT.
 * </p>
 */
@Data // Genera automáticamente getters, setters, equals(), hashCode() y toString().
@AllArgsConstructor // Genera un constructor con todos los parámetros.
public class LoginResponseDTO {

    /** Token JWT asignado al usuario. */
    private String token;

    /** Correo electrónico del usuario autenticado. */
    private String email;

    /** Nombres del usuario. */
    private String nombres;

    /** Apellidos del usuario. */
    private String apellidos;

    /** Rol del usuario en el sistema (ADMIN, COORDINADOR, CUIDADORA). */
    private UserRole role;
}
