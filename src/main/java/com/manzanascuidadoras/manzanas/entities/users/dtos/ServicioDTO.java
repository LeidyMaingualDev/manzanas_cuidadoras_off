package com.manzanascuidadoras.manzanas.entities.users.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ServicioDTO {
    private Long id;
    private String codigo;
    private String nombre;
    private String descripcion;
    private String categoria;
    private String manzana; // OJO: si en la entidad es una relación, aquí mejor exponer solo un string (nombre) o el id.
}
