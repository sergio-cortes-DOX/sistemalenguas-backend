package com.uam.sistemalenguas.controller;

import com.uam.sistemalenguas.model.Inscripcion;
import com.uam.sistemalenguas.service.InscripcionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/inscripciones")
public class InscripcionController {

    @Autowired
    private InscripcionService inscripcionService;

    // Ruta para llamar desde postman
    @PostMapping("/inscribir")
    public ResponseEntity<?> inscribirAlumno(
            @RequestParam Integer alumnoId,
            @RequestParam Integer grupoId) {

        try {
            // Pasa a service
            Inscripcion nuevaInscripcion = inscripcionService.inscribirAlumno(alumnoId, grupoId);
            // Pasa un codigo 200 ok
            return ResponseEntity.ok(nuevaInscripcion);

        } catch (RuntimeException e) {
            // Si el cupo esta agotado se lanza un 400
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}