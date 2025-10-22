package com.manzanascuidadoras.manzanas.entities.users.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ManzanaDTO {
    private Long id;
    private String codigo;
    private String nombre;
    private String localidad;
    private String direccion;
    private MunicipioDTO municipio;
}
