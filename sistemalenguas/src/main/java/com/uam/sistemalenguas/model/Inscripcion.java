package com.uam.sistemalenguas.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "inscripciones")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Inscripcion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "alumno_id", nullable = false)
    private Alumno alumno;

    @ManyToOne
    @JoinColumn(name = "grupo_id", nullable = false)
    private Grupo grupo;

    @Column(name = "estado_curso", length = 20)
    private String estadoCurso = "CURSANDO";

    @Column(name = "estado_pago", length = 20)
    private String estadoPago = "PENDIENTE";

    @Column(name = "fecha_inscripcion")
    private LocalDateTime fechaInscripcion;

    // Esta función se ejecuta automáticamente un milisegundo antes de guardar en MySQL
    @PrePersist
    protected void onCreate() {
        this.fechaInscripcion = LocalDateTime.now();
    }
}