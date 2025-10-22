package com.manzanascuidadoras.manzanas.entities.users.dtos;

public record RegisterEstablecimientoDTO(
        String codigo,
        String nombre,
        String responsable,
        String direccion,
        Long servicioId
) {}
