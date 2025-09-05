package com.example.academic.DTOS;

public class ReporteInscripcionesDTO {
    private String estudiante;
    private String curso;
    private String profesor;
    private String semestre;
    private String ciclo;

    public ReporteInscripcionesDTO(String estudiante, String curso, String profesor, String semestre, String ciclo) {
        this.estudiante = estudiante;
        this.curso = curso;
        this.profesor = profesor;
        this.semestre = semestre;
        this.ciclo = ciclo;
    }
}