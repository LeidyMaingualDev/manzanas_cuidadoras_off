package com.manzanascuidadoras.manzanas.entities.users.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class RegisterManzanaDTO {
    @NotBlank
    private String codigo;

    @NotBlank
    private String nombre;

    @NotBlank
    private String localidad;

    @NotBlank
    private String direccion;

    @NotNull
    private Long municipioId;
}
