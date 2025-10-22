package com.manzanascuidadoras.manzanas.repositories;

import com.manzanascuidadoras.manzanas.entities.users.ManzanaDelCuidado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ManzanaRepository extends JpaRepository<ManzanaDelCuidado, Long> {
}

