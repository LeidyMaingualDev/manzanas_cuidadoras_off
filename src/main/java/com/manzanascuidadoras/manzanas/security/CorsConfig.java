package com.manzanascuidadoras.manzanas.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Configuración global de CORS (Cross-Origin Resource Sharing).
 * <p>
 * Permite que el frontend pueda comunicarse con el backend
 * desde un origen diferente (ej: localhost con distintos puertos).
 * </p>
 */
@Configuration
public class CorsConfig {

    /**
     * Define un bean de configuración para habilitar CORS.
     * <p>
     * Aquí se especifica qué orígenes, métodos y cabeceras
     * están permitidos para acceder a los endpoints de la API.
     * </p>
     *
     * @return WebMvcConfigurer con la configuración de CORS aplicada.
     */
    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/**") // aplica a todos los endpoints
                        .allowedOrigins("http://127.0.0.1:5500") // origen del frontend (puerto de tu HTML/JS)
                        .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS") // métodos permitidos
                        .allowedHeaders("*"); // cabeceras permitidas
            }
        };
    }
}
