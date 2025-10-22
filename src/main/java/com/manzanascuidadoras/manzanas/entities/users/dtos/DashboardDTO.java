package com.manzanascuidadoras.manzanas.entities.users.dtos;

import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class DashboardDTO {
    private long municipios;
    private long manzanas;
    private long servicios;
    private long cuidadoras;
    private List<Map<String, Object>> cuidadorasPorServicio;
}
