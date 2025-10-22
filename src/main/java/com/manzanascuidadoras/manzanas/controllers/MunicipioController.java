package com.manzanascuidadoras.manzanas.controllers;

import com.manzanascuidadoras.manzanas.entities.users.dtos.MunicipioDTO;
import com.manzanascuidadoras.manzanas.entities.users.dtos.RegisterMunicipioDTO;
import com.manzanascuidadoras.manzanas.services.MunicipioService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/municipios")
@RequiredArgsConstructor
public class MunicipioController {

    private final MunicipioService municipioService;

    @GetMapping
    public List<MunicipioDTO> getAll() {
        return municipioService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<MunicipioDTO> getById(@PathVariable Long id) {
        return municipioService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public MunicipioDTO save(@RequestBody RegisterMunicipioDTO dto) {
        return municipioService.save(dto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MunicipioDTO> update(@PathVariable Long id, @RequestBody RegisterMunicipioDTO dto) {
        try {
            return ResponseEntity.ok(municipioService.update(id, dto));
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        if (municipioService.delete(id)) {
            return ResponseEntity.ok("Municipio con id " + id + " eliminado ✅");
        }
        return ResponseEntity.badRequest().body("Error al eliminar municipio con id " + id);
    }
}
