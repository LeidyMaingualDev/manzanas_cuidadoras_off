package com.manzanascuidadoras.manzanas.entities.users.dtos;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class RegisterMunicipioDTO {
    @NotBlank
    private String codigo;

    @NotBlank
    private String nombre;
}
