package com.uam.sistemalenguas.repository;

import com.uam.sistemalenguas.model.Alumno;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AlumnoRepository extends JpaRepository<Alumno, Integer> {
    // Spring crea la consulta SQL solo con leer el nombre del metodo
    Optional<Alumno> findByMatricula(String matricula);
}