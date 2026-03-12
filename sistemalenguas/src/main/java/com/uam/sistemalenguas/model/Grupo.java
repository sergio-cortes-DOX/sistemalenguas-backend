package com.uam.sistemalenguas.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "grupos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Grupo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // Relación de muchos grupos pueden pertenecer a un mismo idioma
    @ManyToOne
    @JoinColumn(name = "idioma_id", nullable = false)
    private Idioma idioma;

    @Column(nullable = false)
    private Integer nivel;

    @Column(nullable = false, length = 20)
    private String trimestre;

    @Column(nullable = false, length = 50)
    private String modalidad;

    @Column(name = "cupo_maximo")
    private Integer cupoMaximo = 20;

    @Column(name = "cupo_actual")
    private Integer cupoActual = 0;
}