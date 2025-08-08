package com.example.academic.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.academic.entities.Inscripciones;
import com.example.academic.entities.Estudiantes;
import com.example.academic.entities.Asignaciones;
import java.util.List;

@Repository
public interface InscripcionesRepository extends JpaRepository<Inscripciones, Integer> {

    List<Inscripciones> findByEstudiante(Estudiantes estudiante);

    List<Inscripciones> findByAsignacion(Asignaciones asignacion);

    boolean existsByEstudianteAndAsignacion(Estudiantes estudiante, Asignaciones asignacion);

    Inscripciones findByEstudianteAndAsignacion(Estudiantes estudiante, Asignaciones asignacion);
}