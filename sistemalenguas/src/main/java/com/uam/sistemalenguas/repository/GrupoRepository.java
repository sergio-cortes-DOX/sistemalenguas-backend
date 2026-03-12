package com.uam.sistemalenguas.repository;

import com.uam.sistemalenguas.model.Grupo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GrupoRepository extends JpaRepository<Grupo, Integer> {
    // Busca grupos por idioma y trimestre
    List<Grupo> findByIdiomaIdAndTrimestre(Integer idiomaId, String trimestre);
}