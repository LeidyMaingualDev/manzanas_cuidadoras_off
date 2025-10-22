package com.manzanascuidadoras.manzanas.controllers;

import com.manzanascuidadoras.manzanas.entities.users.dtos.AuthenticationDTO;
import com.manzanascuidadoras.manzanas.entities.users.dtos.LoginResponseDTO;
import com.manzanascuidadoras.manzanas.entities.users.dtos.RegisterDTO;
import com.manzanascuidadoras.manzanas.entities.users.User;
import com.manzanascuidadoras.manzanas.services.AuthenticationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor // Inyección del AuthenticationService por constructor.
public class AuthenticationController {

    private final AuthenticationService authenticationService;


    @PostMapping("/register")
    public ResponseEntity<User> register(@RequestBody RegisterDTO dto) {
        User user = authenticationService.register(dto);
        return ResponseEntity.ok(user);
    }


    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody AuthenticationDTO dto) {
        LoginResponseDTO response = authenticationService.login(dto);
        return ResponseEntity.ok(response);
    }
}
