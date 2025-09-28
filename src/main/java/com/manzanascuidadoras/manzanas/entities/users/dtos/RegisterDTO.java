package com.manzanascuidadoras.manzanas.entities.users.dtos;

/**
 * DTO para el registro de nuevos usuarios.
 * <p>
 * Implementado como un {@code record}, lo que lo hace inmutable y conciso.
 * Los records en Java generan automáticamente:
 * <ul>
 *   <li>Constructor con todos los parámetros.</li>
 *   <li>Métodos {@code getters} (accesores).</li>
 *   <li>{@code equals()}, {@code hashCode()} y {@code toString()}.</li>
 * </ul>
 * </p>
 *
 * Este DTO se usa para transportar los datos recibidos en el registro
 * sin exponer directamente la entidad {@code User}.
 */
public record RegisterDTO(
        /** Correo electrónico único del usuario. */
        String email,

        /** Contraseña en texto plano (será encriptada antes de guardarse en BD). */
        String password,

        /** Tipo de documento (ej: CC, TI, PASAPORTE, etc.). */
        String tipoDocumento,

        /** Número de documento único del usuario. */
        String documento,

        /** Nombres del usuario. */
        String nombres,

        /** Apellidos del usuario. */
        String apellidos,

        /** Teléfono de contacto. */
        String telefono,

        /** Ciudad de residencia. */
        String ciudad,

        /** Dirección del usuario. */
        String direccion,

        /** Ocupación o profesión del usuario. */
        String ocupacion,

        /** Rol del usuario dentro del sistema (ADMIN, COORDINADOR, CUIDADORA). */
        String role
) {}
