package com.manzanascuidadoras.manzanas.entities.users.dtos;

import lombok.Data;

/**
 * DTO para la autenticación de usuarios.
 * <p>
 * Contiene las credenciales mínimas necesarias
 * para realizar el proceso de login en el sistema.
 * </p>
 */
@Data // Lombok genera automáticamente getters, setters, equals(), hashCode() y toString()
public class AuthenticationDTO {

    /** Correo electrónico del usuario (identificador único). */
    private String email;

    /** Contraseña del usuario en texto plano (será validada contra el hash en BD). */
    private String password;
}
