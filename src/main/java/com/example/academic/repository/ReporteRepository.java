package com.example.academic.repository;

import com.example.academic.DTOS.*;
//import com.example.academic.entities.Cursos;
//import com.example.academic.entities.Inscripciones;
import com.example.academic.entities.Profesores;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReporteRepository extends JpaRepository<Profesores, Integer> {

    // Profesores con sus cursos
    @Query("SELECT new com.example.academic.DTOS.ReporteProfesoresCursosDTO(p.nombre, c.nombre) " +
           "FROM Profesor p JOIN p.cursos c")
    List<ReporteProfesoresCursosDTO> generarReporteProfesoresConCursos();

    // Cursos con su profesor
    @Query("SELECT new com.example.academic.DTOS.ReporteCursosProfesoresDTO(c.nombre, p.nombre) " +
           "FROM Curso c JOIN c.profesor p")
    List<ReporteCursosProfesoresDTO> generarReporteCursosConProfesor();

    // Estudiantes con cantidad de inscripciones
    @Query("SELECT new com.example.academic.DTOS.ReporteEstudiantesInscripcionesDTO(e.nombre, COUNT(i)) " +
           "FROM Inscripciones i JOIN i.estudiante e GROUP BY e.nombre")
    List<ReporteEstudiantesInscripcionesDTO> generarReporteEstudiantesInscritos();

    // Inscripciones (Estudiante + Curso)
    @Query("SELECT new com.example.academic.DTOS.ReporteInscripcionesDTO(e.nombre, c.nombre) " +
           "FROM Inscripciones i JOIN i.estudiante e JOIN i.curso c")
    List<ReporteInscripcionesDTO> generarReporteInscripciones();
}
