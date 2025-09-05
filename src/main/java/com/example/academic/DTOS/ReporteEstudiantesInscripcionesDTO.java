package com.example.academic.DTOS;


public class ReporteEstudiantesInscripcionesDTO {
    private String nombreEstudiante;
    private Long totalInscripciones;

    public ReporteEstudiantesInscripcionesDTO(String nombreEstudiante, Long totalInscripciones) {
        this.nombreEstudiante = nombreEstudiante;
        this.totalInscripciones = totalInscripciones;
    }
}