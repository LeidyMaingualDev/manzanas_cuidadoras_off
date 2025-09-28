package com.manzanascuidadoras.manzanas.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controlador de prueba para verificar el acceso a endpoints protegidos.
 * <p>
 * Este controlador expone un endpoint sencillo que permite comprobar
 * si la autenticación con JWT está funcionando correctamente.
 * </p>
 */
@RestController
public class TestController {

    /**
     * Endpoint de prueba que solo puede ser accedido
     * si el usuario está autenticado con un JWT válido.
     *
     * @return Mensaje de confirmación de acceso exitoso.
     */
    @GetMapping("/user/profile")
    public String profile() {
        return "Accediste a un endpoint protegido con JWT ✅";
    }
}
