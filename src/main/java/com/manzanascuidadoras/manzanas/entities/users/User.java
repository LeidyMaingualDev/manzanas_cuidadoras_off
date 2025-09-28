package com.manzanascuidadoras.manzanas.entities.users;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.Collection;
import java.util.List;

/**
 * Entidad que representa a un usuario en el sistema.
 * Implementa la interfaz {@link UserDetails} de Spring Security
 * para integrarse con el proceso de autenticación y autorización.
 */
@Entity
@Table(name = "users") // Define el nombre de la tabla en la BD
@Getter // Genera automáticamente getters
@Setter // Genera automáticamente setters
@NoArgsConstructor // Constructor sin parámetros
@AllArgsConstructor // Constructor con todos los parámetros
@Builder // Permite construir objetos con el patrón Builder
public class User implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Se genera automáticamente con autoincremento (IDENTITY)
    private Long id; // Identificador único para cada usuario

    // --- Datos de login ---

    @Column(unique = true, nullable = false) // El email debe ser único y obligatorio
    private String email;

    @Column(nullable = false) // No puede ser nulo (campo obligatorio)
    private String password;

    // --- Datos generales ---

    private String tipoDocumento; // Tipo de documento del usuario

    @Column(unique = true) // El documento debe ser único
    private String documento;

    // Datos personales adicionales
    private String nombres;
    private String apellidos;
    private String telefono;
    private String ciudad;
    private String direccion;
    private String ocupacion;

    // --- Rol ---
    @Enumerated(EnumType.STRING) // El rol se guarda como texto en la BD
    private UserRole role; // Rol del usuario (define permisos dentro del sistema)

    // --- Métodos de Spring Security ---

    /**
     * Devuelve la lista de roles (authorities) que tiene el usuario.
     * Spring Security utiliza esto para verificar si puede acceder a un endpoint.
     */
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_" + role.name()));
    }

    /**
     * Retorna el identificador del usuario en el contexto de Spring Security.
     * En este caso se usa el email como nombre de usuario.
     */
    @Override
    public String getUsername() {
        return email;
    }

    // Métodos de verificación de estado de la cuenta
    @Override
    public boolean isAccountNonExpired() {
        return true; // ¿La cuenta está expirada?
    }

    @Override
    public boolean isAccountNonLocked() {
        return true; // ¿La cuenta está bloqueada?
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true; // ¿Las credenciales son válidas?
    }

    @Override
    public boolean isEnabled() {
        return true; // ¿La cuenta está habilitada?
    }
}
