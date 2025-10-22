package com.manzanascuidadoras.manzanas.services;

import com.manzanascuidadoras.manzanas.entities.users.Municipio;
import com.manzanascuidadoras.manzanas.repositories.MunicipioRepository;
import com.manzanascuidadoras.manzanas.entities.users.dtos.MunicipioDTO;
import com.manzanascuidadoras.manzanas.entities.users.dtos.RegisterMunicipioDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MunicipioService {

    private final MunicipioRepository municipioRepository;

    public List<MunicipioDTO> getAll() {
        return municipioRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public Optional<MunicipioDTO> getById(Long id) {
        return municipioRepository.findById(id)
                .map(this::convertToDTO);
    }

    public MunicipioDTO save(RegisterMunicipioDTO dto) {
        Municipio municipio = new Municipio();
        municipio.setCodigo(dto.getCodigo());
        municipio.setNombre(dto.getNombre());
        return convertToDTO(municipioRepository.save(municipio));
    }

    public MunicipioDTO update(Long id, RegisterMunicipioDTO dto) {
        Municipio municipio = municipioRepository.findById(id).orElseThrow();
        municipio.setCodigo(dto.getCodigo());
        municipio.setNombre(dto.getNombre());
        return convertToDTO(municipioRepository.save(municipio));
    }

    public boolean delete(Long id) {
        if (municipioRepository.existsById(id)) {
            municipioRepository.deleteById(id);
            return true;
        }
        return false;
    }

    private MunicipioDTO convertToDTO(Municipio municipio) {
        return new MunicipioDTO(
                municipio.getId(),
                municipio.getCodigo(),
                municipio.getNombre()
        );
    }
}
