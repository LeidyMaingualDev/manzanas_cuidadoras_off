package com.manzanascuidadoras.manzanas.entities.users;

/**
 * Enum que representa los diferentes roles de usuario dentro del sistema.
 *
 * Cada rol define el nivel de permisos y responsabilidades que tiene el usuario.
 */
public enum UserRole {
    /** Rol con control total sobre el sistema */
    ADMIN,

    /** Responsable de gestionar una o varias manzanas */
    COORDINADOR,

    /** Usuaria principal que realiza las labores asignadas */
    CUIDADORA
}
