package com.manzanascuidadoras.manzanas.services;

import com.manzanascuidadoras.manzanas.entities.users.User;
import com.manzanascuidadoras.manzanas.entities.users.UserRole;
import com.manzanascuidadoras.manzanas.entities.users.dtos.AuthenticationDTO;
import com.manzanascuidadoras.manzanas.entities.users.dtos.LoginResponseDTO;
import com.manzanascuidadoras.manzanas.entities.users.dtos.RegisterDTO;
import com.manzanascuidadoras.manzanas.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor // Lombok genera constructor con los parámetros finales automáticamente
public class AuthenticationService {

    private final UserRepository userRepository; // acceso a la BD
    private final PasswordEncoder passwordEncoder; // para encriptar y validar contraseñas
    private final TokenService tokenService; // para generar y validar JWT

    public User register(RegisterDTO dto) {
        UserRole role = UserRole.valueOf(dto.role().toUpperCase()); // convierte el String recibido en enum UserRole

        User user = User.builder()
                .email(dto.email())
                .password(passwordEncoder.encode(dto.password())) // encripta la contraseña antes de guardarla
                .tipoDocumento(dto.tipoDocumento())
                .documento(dto.documento())
                .nombres(dto.nombres())
                .apellidos(dto.apellidos())
                .telefono(dto.telefono())
                .ciudad(dto.ciudad())
                .direccion(dto.direccion())
                .ocupacion(dto.ocupacion())
                .role(role)
                .build();

        return userRepository.save(user); // guarda el usuario en la BD
    }


    public LoginResponseDTO login(AuthenticationDTO dto) {
        // Buscar usuario en BD
        User user = userRepository.findByEmail(dto.getEmail())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        // Validar contraseña
        if (!passwordEncoder.matches(dto.getPassword(), user.getPassword())) {
            throw new RuntimeException("Credenciales inválidas");
        }

        // Generar JWT
        String token = tokenService.generateToken(user);

        // Devolver respuesta con token + datos del usuario
        return new LoginResponseDTO(
                token,
                user.getEmail(),
                user.getNombres(),
                user.getApellidos(),
                user.getRole()
        );
    }
}
