package com.example.academic.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.academic.entities.Cursos;

import java.util.List;

@Repository
public interface CursosRepository extends JpaRepository<Cursos, Integer> {

    boolean existsByNombre(String nombre);

    Cursos findByNombre(String nombre);

    // Nuevo: búsqueda por nombre (parcial, sin importar mayúsculas/minúsculas)
    List<Cursos> findByNombreContainingIgnoreCase(String nombre);
}
