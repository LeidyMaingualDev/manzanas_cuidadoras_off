package com.manzanascuidadoras.manzanas.controllers;

import com.manzanascuidadoras.manzanas.entities.users.dtos.EstablecimientoDTO;
import com.manzanascuidadoras.manzanas.entities.users.dtos.RegisterEstablecimientoDTO;
import com.manzanascuidadoras.manzanas.services.EstablecimientoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/establecimientos")
@RequiredArgsConstructor
public class EstablecimientoController {

    private final EstablecimientoService establecimientoService;

    @GetMapping
    public List<EstablecimientoDTO> getAll() {
        return establecimientoService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<EstablecimientoDTO> getById(@PathVariable Long id) {
        var dto = establecimientoService.getById(id);
        return dto != null ? ResponseEntity.ok(dto) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<EstablecimientoDTO> create(@RequestBody RegisterEstablecimientoDTO dto) {
        return ResponseEntity.ok(establecimientoService.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EstablecimientoDTO> update(@PathVariable Long id, @RequestBody RegisterEstablecimientoDTO dto) {
        try {
            return ResponseEntity.ok(establecimientoService.update(id, dto));
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        return establecimientoService.delete(id)
                ? ResponseEntity.ok("Establecimiento eliminado ✅")
                : ResponseEntity.badRequest().body("No se pudo eliminar ❌");
    }
}
