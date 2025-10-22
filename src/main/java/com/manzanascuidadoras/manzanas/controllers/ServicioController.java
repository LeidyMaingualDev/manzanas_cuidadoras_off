package com.manzanascuidadoras.manzanas.controllers;

import com.manzanascuidadoras.manzanas.entities.users.dtos.ServicioDTO;
import com.manzanascuidadoras.manzanas.entities.users.dtos.RegisterServicioDTO;
import com.manzanascuidadoras.manzanas.services.ServicioService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/servicios")
@RequiredArgsConstructor
public class ServicioController {

    private final ServicioService servicioService;

    @GetMapping
    public List<ServicioDTO> listar() {
        return servicioService.listarServicios();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ServicioDTO> obtener(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(servicioService.obtenerServicio(id));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<ServicioDTO> crear(@RequestBody RegisterServicioDTO dto) {
        return ResponseEntity.ok(servicioService.crearServicio(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ServicioDTO> actualizar(@PathVariable Long id, @RequestBody RegisterServicioDTO dto) {
        try {
            return ResponseEntity.ok(servicioService.actualizarServicio(id, dto));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminar(@PathVariable Long id) {
        if (servicioService.eliminarServicio(id)) {
            return ResponseEntity.ok("Servicio con id " + id + " eliminado ✅");
        }
        return ResponseEntity.badRequest().body("Error al eliminar servicio con id " + id);
    }
}
