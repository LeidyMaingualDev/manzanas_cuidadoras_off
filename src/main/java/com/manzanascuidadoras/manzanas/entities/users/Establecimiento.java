package com.manzanascuidadoras.manzanas.entities.users;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "establecimientos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Establecimiento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String codigo;

    @Column(nullable = false)
    private String nombre;

    @Column
    private String responsable;

    @Column(nullable = false)
    private String direccion;

    // Relación: muchos establecimientos pueden pertenecer a un servicio
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "servicio_id", nullable = false)
    @ToString.Exclude
    private Servicio servicio;
}
