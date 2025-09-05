package com.example.academic.DTOS;

public class ReporteProfesoresCursosDTO {
    private String nombreProfesor;
    private Long totalCursos;

    public ReporteProfesoresCursosDTO(String nombreProfesor, Long totalCursos) {
        this.nombreProfesor = nombreProfesor;
        this.totalCursos = totalCursos;
    }
}