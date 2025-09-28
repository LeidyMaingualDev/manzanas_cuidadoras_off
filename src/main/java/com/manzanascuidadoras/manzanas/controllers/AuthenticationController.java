package com.manzanascuidadoras.manzanas.controllers;

import com.manzanascuidadoras.manzanas.entities.users.dtos.AuthenticationDTO;
import com.manzanascuidadoras.manzanas.entities.users.dtos.LoginResponseDTO;
import com.manzanascuidadoras.manzanas.entities.users.dtos.RegisterDTO;
import com.manzanascuidadoras.manzanas.entities.users.User;
import com.manzanascuidadoras.manzanas.services.AuthenticationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controlador REST para la autenticación y registro de usuarios.
 * <p>
 * Expone los endpoints principales:
 * <ul>
 *     <li><b>/auth/register</b>: registro de nuevos usuarios (ADMIN, COORDINADOR, CUIDADORA).</li>
 *     <li><b>/auth/login</b>: inicio de sesión con generación de token JWT.</li>
 * </ul>
 * </p>
 */
@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor // Inyección del AuthenticationService por constructor.
public class AuthenticationController {

    private final AuthenticationService authenticationService;

    /**
     * Endpoint para registrar nuevos usuarios.
     *
     * @param dto Datos de registro enviados en formato JSON.
     * @return Objeto {@link User} recién creado y almacenado en la BD.
     */
    @PostMapping("/register")
    public ResponseEntity<User> register(@RequestBody RegisterDTO dto) {
        User user = authenticationService.register(dto);
        return ResponseEntity.ok(user);
    }

    /**
     * Endpoint para iniciar sesión.
     * <p>
     * Valida las credenciales del usuario (email + password) y,
     * si son correctas, devuelve un token JWT con la información
     * básica del usuario.
     * </p>
     *
     * @param dto Credenciales del usuario.
     * @return {@link LoginResponseDTO} con token JWT, email, nombre, apellidos y rol.
     */
    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody AuthenticationDTO dto) {
        LoginResponseDTO response = authenticationService.login(dto);
        return ResponseEntity.ok(response);
    }
}
