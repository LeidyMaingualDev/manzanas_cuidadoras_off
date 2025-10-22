package com.manzanascuidadoras.manzanas.controllers;

import com.manzanascuidadoras.manzanas.entities.users.dtos.ManzanaDTO;
import com.manzanascuidadoras.manzanas.entities.users.dtos.RegisterManzanaDTO;
import com.manzanascuidadoras.manzanas.services.ManzanaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/manzanas")
@RequiredArgsConstructor
public class ManzanaController {

    private final ManzanaService manzanaService;

    @GetMapping
    public List<ManzanaDTO> getAll() {
        return manzanaService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ManzanaDTO> getById(@PathVariable Long id) {
        return manzanaService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<ManzanaDTO> save(@RequestBody RegisterManzanaDTO manzana) {
        return ResponseEntity.ok(manzanaService.save(manzana));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ManzanaDTO> update(@PathVariable Long id, @RequestBody RegisterManzanaDTO manzana) {
        try {
            return ResponseEntity.ok(manzanaService.update(id, manzana));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        if (manzanaService.delete(id)) {
            return ResponseEntity.ok("Manzana con id " + id + " eliminada ✅");
        }
        return ResponseEntity.badRequest().body("Error al eliminar la manzana con id " + id);
    }
}
