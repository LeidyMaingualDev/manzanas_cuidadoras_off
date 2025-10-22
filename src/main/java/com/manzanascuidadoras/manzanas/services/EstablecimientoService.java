package com.manzanascuidadoras.manzanas.services;

import com.manzanascuidadoras.manzanas.entities.users.Establecimiento;
import com.manzanascuidadoras.manzanas.entities.users.dtos.EstablecimientoDTO;
import com.manzanascuidadoras.manzanas.entities.users.dtos.RegisterEstablecimientoDTO;
import com.manzanascuidadoras.manzanas.repositories.IEstablecimientoRepository;
import com.manzanascuidadoras.manzanas.repositories.ServicioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EstablecimientoService {

    private final IEstablecimientoRepository establecimientoRepository;
    private final ServicioRepository servicioRepository;

    // Conversión Entidad → DTO
    private EstablecimientoDTO convertToDTO(Establecimiento entity) {
        return new EstablecimientoDTO(
                entity.getId(),
                entity.getCodigo(),
                entity.getNombre(),
                entity.getResponsable(),
                entity.getDireccion(),
                entity.getServicio().getId(),
                entity.getServicio().getNombre()
        );
    }

    public List<EstablecimientoDTO> getAll() {
        return establecimientoRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    public EstablecimientoDTO getById(Long id) {
        return establecimientoRepository.findById(id)
                .map(this::convertToDTO)
                .orElse(null);
    }

    public EstablecimientoDTO create(RegisterEstablecimientoDTO dto) {
        var servicio = servicioRepository.findById(dto.servicioId()).orElseThrow();

        Establecimiento establecimiento = new Establecimiento();
        establecimiento.setCodigo(dto.codigo());
        establecimiento.setNombre(dto.nombre());
        establecimiento.setResponsable(dto.responsable());
        establecimiento.setDireccion(dto.direccion());
        establecimiento.setServicio(servicio);

        return convertToDTO(establecimientoRepository.save(establecimiento));
    }

    public EstablecimientoDTO update(Long id, RegisterEstablecimientoDTO dto) {
        Establecimiento est = establecimientoRepository.findById(id).orElseThrow();

        est.setCodigo(dto.codigo());
        est.setNombre(dto.nombre());
        est.setResponsable(dto.responsable());
        est.setDireccion(dto.direccion());

        if (dto.servicioId() != null) {
            var servicio = servicioRepository.findById(dto.servicioId()).orElseThrow();
            est.setServicio(servicio);
        }

        return convertToDTO(establecimientoRepository.save(est));
    }

    public boolean delete(Long id) {
        if (establecimientoRepository.existsById(id)) {
            establecimientoRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
