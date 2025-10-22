package com.manzanascuidadoras.manzanas.repositories;

import com.manzanascuidadoras.manzanas.entities.users.User;
import com.manzanascuidadoras.manzanas.entities.users.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    long countByRole(UserRole role);

}
