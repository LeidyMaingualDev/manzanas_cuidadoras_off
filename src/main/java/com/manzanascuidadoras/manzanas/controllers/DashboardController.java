package com.manzanascuidadoras.manzanas.controllers;

import com.manzanascuidadoras.manzanas.entities.users.dtos.DashboardDTO;
import com.manzanascuidadoras.manzanas.services.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/dashboard")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://127.0.0.1:5500")
public class DashboardController {

    private final DashboardService dashboardService;

    @GetMapping
    public ResponseEntity<DashboardDTO> getDashboard() {
        return ResponseEntity.ok(dashboardService.getDashboardData());
    }
}
