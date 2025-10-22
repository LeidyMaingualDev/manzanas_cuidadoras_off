package com.manzanascuidadoras.manzanas.entities.users.dtos;

public record RegisterServicioDTO(
        String codigo,
        String nombre,
        String descripcion,
        String categoria,
        Long manzanaId // Relación con Manzana, solo envías el id
) {}
