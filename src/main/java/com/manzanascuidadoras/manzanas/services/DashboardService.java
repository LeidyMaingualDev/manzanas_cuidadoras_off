package com.manzanascuidadoras.manzanas.services;

import com.manzanascuidadoras.manzanas.entities.users.UserRole;
import com.manzanascuidadoras.manzanas.entities.users.dtos.DashboardDTO;
import com.manzanascuidadoras.manzanas.repositories.ManzanaRepository;
import com.manzanascuidadoras.manzanas.repositories.MunicipioRepository;
import com.manzanascuidadoras.manzanas.repositories.ServicioRepository;
import com.manzanascuidadoras.manzanas.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
public class DashboardService {

    private final MunicipioRepository municipioRepository;
    private final ManzanaRepository manzanaRepository;
    private final ServicioRepository servicioRepository;
    private final UserRepository userRepository;

    public DashboardDTO getDashboardData() {
        DashboardDTO dto = new DashboardDTO();

        dto.setMunicipios(municipioRepository.count());
        dto.setManzanas(manzanaRepository.count());
        dto.setServicios(servicioRepository.count());
        dto.setCuidadoras(userRepository.countByRole(UserRole.CUIDADORA));

        // Ejemplo de gráfica
        List<Map<String, Object>> cuidadorasPorServicio = servicioRepository.findAll()
                .stream()
                .map(servicio -> {
                    Map<String, Object> item = new HashMap<>();
                    item.put("servicio", servicio.getNombre());
                    item.put("total", 0); // aquí luego va la relación real
                    return item;
                }).toList();

        dto.setCuidadorasPorServicio(cuidadorasPorServicio);

        return dto;
    }
}
