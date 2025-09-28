package com.manzanascuidadoras.manzanas.repositories;

import com.manzanascuidadoras.manzanas.entities.users.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * Repositorio para la entidad {@link User}.
 *
 * Extiende de {@link JpaRepository}, lo que permite:
 * - Realizar operaciones CRUD sobre usuarios.
 * - Usar métodos personalizados de consulta basados en nombres.
 *
 * @see User
 */
public interface UserRepository extends JpaRepository<User, Long> {

    /**
     * Busca un usuario por su email.
     *
     * @param email correo electrónico del usuario a buscar.
     * @return un {@link Optional} que contiene el usuario si existe,
     *         o {@link Optional#empty()} si no se encuentra.
     */
    Optional<User> findByEmail(String email);
}
