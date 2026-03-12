package com.uam.sistemalenguas.repository;

import com.uam.sistemalenguas.model.Idioma;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface IdiomaRepository extends JpaRepository<Idioma, Integer> {
    Optional<Idioma> findByNombre(String nombre);
}