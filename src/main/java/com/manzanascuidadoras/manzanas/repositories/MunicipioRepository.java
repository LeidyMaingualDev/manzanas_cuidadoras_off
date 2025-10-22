package com.manzanascuidadoras.manzanas.repositories;

import com.manzanascuidadoras.manzanas.entities.users.Municipio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MunicipioRepository extends JpaRepository<Municipio, Long> {
}
