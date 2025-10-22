package com.manzanascuidadoras.manzanas.entities.users.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EstablecimientoDTO {
    private Long id;
    private String codigo;
    private String nombre;
    private String responsable;
    private String direccion;
    private Long servicioId;       // formato plano → id del servicio
    private String servicioNombre; // formato plano → nombre del servicio
}
