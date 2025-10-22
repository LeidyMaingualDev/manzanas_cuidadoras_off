package com.manzanascuidadoras.manzanas.entities.users;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "servicios")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Servicio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String codigo;

    @Column(nullable = false)
    private String nombre;

    @Column(length = 500)
    private String descripcion;

    @Column(nullable = false)
    private String categoria; // Ejemplo: "Salud", "Educación", "Bienestar"

    // Relación con Manzana
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "manzana_id", nullable = false)
    private ManzanaDelCuidado manzana;
}
