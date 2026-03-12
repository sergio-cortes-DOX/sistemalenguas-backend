package com.uam.sistemalenguas.service;

import com.uam.sistemalenguas.model.Alumno;
import com.uam.sistemalenguas.model.Grupo;
import com.uam.sistemalenguas.model.Inscripcion;
import com.uam.sistemalenguas.repository.AlumnoRepository;
import com.uam.sistemalenguas.repository.GrupoRepository;
import com.uam.sistemalenguas.repository.InscripcionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class InscripcionService {

    @Autowired
    private InscripcionRepository inscripcionRepository;

    @Autowired
    private GrupoRepository grupoRepository;

    @Autowired
    private AlumnoRepository alumnoRepository;

    @Transactional
    public Inscripcion inscribirAlumno(Integer alumnoId, Integer grupoId) {

        // Buscar alumno y grupo en la BD
        Alumno alumno = alumnoRepository.findById(alumnoId)
                .orElseThrow(() -> new RuntimeException("Alumno no encontrado."));
        Grupo grupo = grupoRepository.findById(grupoId)
                .orElseThrow(() -> new RuntimeException("Grupo no encontrado."));

        // FILTRO 1, Restricción Trimestral (Solo 1 idioma por trimestre)
        List<Inscripcion> inscripcionesDelTrimestre = inscripcionRepository
                .findByAlumnoIdAndGrupoTrimestre(alumnoId, grupo.getTrimestre());

        if (!inscripcionesDelTrimestre.isEmpty()) {
            throw new RuntimeException("El alumno ya está inscrito en un curso para el trimestre: " + grupo.getTrimestre());
        }

        // FILTRO2, Control de Cupo Estricto
        if (grupo.getCupoActual() >= grupo.getCupoMaximo()) {
            throw new RuntimeException("cupo agotado, por restricciones");
        }

        // FILTRO 3, Seriación (Solo aplica si el nivel es mayor a 1)
        if (grupo.getNivel() > 1) {
            int nivelAnterior = grupo.getNivel() - 1;
            Optional<Inscripcion> cursoAnterior = inscripcionRepository
                    .findByAlumnoIdAndGrupoIdiomaIdAndGrupoNivelAndEstadoCurso(
                            alumnoId, grupo.getIdioma().getId(), nivelAnterior, "APROBADO");

            if (cursoAnterior.isEmpty()) {
                throw new RuntimeException("El alumno no cuenta con el nivel " + nivelAnterior + " aprobado en este idioma.");
            }
        }

        // Si pasa todos los filtros, se crea el "ticket" de inscripción
        Inscripcion nuevaInscripcion = new Inscripcion();
        nuevaInscripcion.setAlumno(alumno);
        nuevaInscripcion.setGrupo(grupo);
        nuevaInscripcion.setEstadoCurso("CURSANDO");
        nuevaInscripcion.setEstadoPago("PENDIENTE");

        // Aumenta el contador del grupo y lo guardamos
        grupo.setCupoActual(grupo.getCupoActual() + 1);
        grupoRepository.save(grupo);

        // Guarda y devuelve el nuevo registro
        return inscripcionRepository.save(nuevaInscripcion);
    }
}