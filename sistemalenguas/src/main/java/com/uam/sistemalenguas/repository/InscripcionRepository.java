package com.uam.sistemalenguas.repository;

import com.uam.sistemalenguas.model.Inscripcion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface InscripcionRepository extends JpaRepository<Inscripcion, Integer> {
    // Para revisar si el alumno ya metió un idioma este trimestre
    List<Inscripcion> findByAlumnoIdAndGrupoTrimestre(Integer alumnoId, String trimestre);

    // Para revisar la seriación: busca si aprobó el nivel anterior de ese idioma
    Optional<Inscripcion> findByAlumnoIdAndGrupoIdiomaIdAndGrupoNivelAndEstadoCurso(
            Integer alumnoId, Integer idiomaId, Integer nivel, String estadoCurso);
}