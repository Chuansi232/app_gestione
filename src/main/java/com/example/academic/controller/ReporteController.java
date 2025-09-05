package com.example.academic.controller;


import com.example.academic.DTOS.ReporteCursosProfesoresDTO;
import com.example.academic.DTOS.ReporteEstudiantesInscripcionesDTO;
import com.example.academic.DTOS.ReporteInscripcionesDTO;
import com.example.academic.DTOS.ReporteProfesoresCursosDTO;
importcom.example.academic.service.ReporteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reportes")
public class ReporteController {

    private final ReporteService reporteService;

    public ReporteController(ReporteService reporteService) {
        this.reporteService = reporteService;
    }

    // 🔹 Reporte 1: Inscripciones con detalle de estudiante, curso, profesor, semestre y ciclo
    @GetMapping("/inscripciones")
    public List<ReporteInscripcionesDTO> obtenerReporteInscripciones() {
        return reporteService.generarReporteInscripciones();
    }

    // 🔹 Reporte 2: Profesores con número de cursos que imparten
    @GetMapping("/profesores-cursos")
    public List<ReporteProfesoresCursosDTO> obtenerReporteProfesoresCursos() {
        return reporteService.generarReporteProfesoresConCursos();
    }

    // 🔹 Reporte 3: Estudiantes con cantidad de cursos inscritos
    @GetMapping("/estudiantes-inscripciones")
    public List<ReporteEstudiantesInscripcionesDTO> obtenerReporteEstudiantesInscripciones() {
        return reporteService.generarReporteEstudiantesInscritos();
    }

    // 🔹 Reporte 4: Cursos con su profesor asignado
    @GetMapping("/cursos-profesor")
    public List<ReporteCursosProfesoresDTO> obtenerReporteCursosProfesor() {
        return reporteService.generarReporteCursosConProfesor();
    }
}