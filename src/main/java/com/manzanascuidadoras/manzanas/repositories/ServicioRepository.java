package com.manzanascuidadoras.manzanas.repositories;

import com.manzanascuidadoras.manzanas.entities.users.Servicio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ServicioRepository extends JpaRepository<Servicio, Long> {
}
