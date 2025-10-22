package com.manzanascuidadoras.manzanas.services;

import com.manzanascuidadoras.manzanas.entities.users.ManzanaDelCuidado;
import com.manzanascuidadoras.manzanas.entities.users.Municipio;
import com.manzanascuidadoras.manzanas.entities.users.dtos.ManzanaDTO;
import com.manzanascuidadoras.manzanas.entities.users.dtos.RegisterManzanaDTO;
import com.manzanascuidadoras.manzanas.entities.users.dtos.MunicipioDTO;
import com.manzanascuidadoras.manzanas.repositories.ManzanaRepository;
import com.manzanascuidadoras.manzanas.repositories.MunicipioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ManzanaService {

    private final ManzanaRepository manzanaRepository;
    private final MunicipioRepository municipioRepository;

    public List<ManzanaDTO> getAll() {
        return manzanaRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public Optional<ManzanaDTO> getById(Long id) {
        return manzanaRepository.findById(id).map(this::toDTO);
    }

    public ManzanaDTO save(RegisterManzanaDTO request) {
        Municipio municipio = municipioRepository.findById(request.getMunicipioId())
                .orElseThrow(() -> new RuntimeException("Municipio no encontrado con id " + request.getMunicipioId()));

        ManzanaDelCuidado manzana = ManzanaDelCuidado.builder()
                .codigo(request.getCodigo())
                .nombre(request.getNombre())
                .localidad(request.getLocalidad())
                .direccion(request.getDireccion())
                .municipio(municipio)
                .build();

        return toDTO(manzanaRepository.save(manzana));
    }

    public ManzanaDTO update(Long id, RegisterManzanaDTO request) {
        ManzanaDelCuidado manzana = manzanaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Manzana no encontrada"));

        manzana.setCodigo(request.getCodigo());
        manzana.setNombre(request.getNombre());
        manzana.setLocalidad(request.getLocalidad());
        manzana.setDireccion(request.getDireccion());

        Municipio municipio = municipioRepository.findById(request.getMunicipioId())
                .orElseThrow(() -> new RuntimeException("Municipio no encontrado con id " + request.getMunicipioId()));
        manzana.setMunicipio(municipio);

        return toDTO(manzanaRepository.save(manzana));
    }

    public boolean delete(Long id) {
        if (manzanaRepository.existsById(id)) {
            manzanaRepository.deleteById(id);
            return true;
        }
        return false;
    }

    // ---------- Mapper ----------
    private ManzanaDTO toDTO(ManzanaDelCuidado entity) {
        return new ManzanaDTO(
                entity.getId(),
                entity.getCodigo(),
                entity.getNombre(),
                entity.getLocalidad(),
                entity.getDireccion(),
                new MunicipioDTO(entity.getMunicipio().getId(), entity.getMunicipio().getCodigo(), entity.getMunicipio().getNombre())
        );
    }
}
