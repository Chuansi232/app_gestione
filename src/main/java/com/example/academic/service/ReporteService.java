package com.example.academic.service;

import com.example.academic.DTOS.ReporteCursosProfesoresDTO;
import com.example.academic.DTOS.ReporteEstudiantesInscripcionesDTO;
import com.example.academic.DTOS.ReporteInscripcionesDTO;
import com.example.academic.DTOS.ReporteProfesoresCursosDTO;
import com.example.academic.repository.ReporteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReporteService {

    private final ReporteRepository reporteRepository;

    public ReporteService(ReporteRepository reporteRepository) {
        this.reporteRepository = reporteRepository;
    }


    public List<ReporteProfesoresCursosDTO> generarReporteProfesoresConCursos() {
        return reporteRepository.generarReporteProfesoresConCursos();
    }

    public List<ReporteEstudiantesInscripcionesDTO> generarReporteEstudiantesInscritos() {
        return reporteRepository.generarReporteEstudiantesInscritos();
    }

    public List<ReporteCursosProfesoresDTO> generarReporteCursosConProfesor() {
        return reporteRepository.generarReporteCursosConProfesor();
    }
}