package com.manzanascuidadoras.manzanas.entities.users;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "manzanas")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ManzanaDelCuidado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String codigo;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false)
    private String localidad;

    @Column(nullable = false)
    private String direccion;

    // Relación con Municipio
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "municipio_id", nullable = false)
    private Municipio municipio;
}
