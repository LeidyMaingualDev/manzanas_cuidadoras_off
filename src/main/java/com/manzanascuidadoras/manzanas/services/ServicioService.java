package com.manzanascuidadoras.manzanas.services;

import com.manzanascuidadoras.manzanas.entities.users.Servicio;
import com.manzanascuidadoras.manzanas.entities.users.dtos.ServicioDTO;
import com.manzanascuidadoras.manzanas.entities.users.dtos.RegisterServicioDTO;
import com.manzanascuidadoras.manzanas.repositories.ManzanaRepository;
import com.manzanascuidadoras.manzanas.repositories.ServicioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ServicioService {

    private final ServicioRepository servicioRepository;
    private final ManzanaRepository manzanaRepository;

    // LISTAR
    public List<ServicioDTO> listarServicios() {
        return servicioRepository.findAll().stream()
                .map(this::toDTO)
                .toList();
    }

    // OBTENER POR ID
    public ServicioDTO obtenerServicio(Long id) {
        Servicio servicio = servicioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Servicio no encontrado con id " + id));
        return toDTO(servicio);
    }

    // CREAR
    public ServicioDTO crearServicio(RegisterServicioDTO dto) {
        var manzana = manzanaRepository.findById(dto.manzanaId())
                .orElseThrow(() -> new RuntimeException("Manzana no encontrada con id " + dto.manzanaId()));

        Servicio servicio = Servicio.builder()
                .codigo(dto.codigo())
                .nombre(dto.nombre())
                .descripcion(dto.descripcion())
                .categoria(dto.categoria())
                .manzana(manzana)
                .build();

        return toDTO(servicioRepository.save(servicio));
    }

    // ACTUALIZAR
    public ServicioDTO actualizarServicio(Long id, RegisterServicioDTO dto) {
        Servicio existente = servicioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Servicio no encontrado con id " + id));

        existente.setCodigo(dto.codigo());
        existente.setNombre(dto.nombre());
        existente.setDescripcion(dto.descripcion());
        existente.setCategoria(dto.categoria());

        var manzana = manzanaRepository.findById(dto.manzanaId())
                .orElseThrow(() -> new RuntimeException("Manzana no encontrada con id " + dto.manzanaId()));
        existente.setManzana(manzana);

        return toDTO(servicioRepository.save(existente));
    }

    // ELIMINAR
    public boolean eliminarServicio(Long id) {
        if (!servicioRepository.existsById(id)) {
            return false;
        }
        servicioRepository.deleteById(id);
        return true;
    }

    // ---------- MAPPER ----------
    private ServicioDTO toDTO(Servicio entity) {
        return ServicioDTO.builder()
                .id(entity.getId())
                .codigo(entity.getCodigo())
                .nombre(entity.getNombre())
                .descripcion(entity.getDescripcion())
                .categoria(entity.getCategoria())
                .manzana(entity.getManzana().getNombre()) // o entity.getManzana().getId()
                .build();
    }
}


